package com.footballpredictor.data

import android.content.Context
import java.util.*
import java.util.concurrent.TimeUnit

class FootballRepository(context: Context) {

    private val userPreferences = UserPreferences(context)
    private val users = mutableListOf<User>()
    private val matches = mutableListOf<Match>()
    private val predictions = mutableMapOf<String, MutableList<Prediction>>() // userId -> predictions

    init {
        // Initialize with sample matches for current week
        initializeSampleMatches()
    }

    // User methods
    suspend fun saveUser(user: User) {
        val existingUserIndex = users.indexOfFirst { it.email == user.email }
        if (existingUserIndex >= 0) {
            users[existingUserIndex] = user
        } else {
            users.add(user)
        }
        userPreferences.saveUser(user)
    }

    fun getUserFlow() = userPreferences.userFlow

    fun getUserByEmail(email: String): User? {
        return users.find { it.email == email }
    }

    fun getAllUsers(): List<User> = users.toList()

    // Match methods
    fun getMatches(): List<Match> = matches.toList()

    fun getUpcomingMatches(): List<Match> {
        val now = System.currentTimeMillis()
        return matches.filter { it.matchDateTime > now && it.status == MatchStatus.SCHEDULED }
            .sortedBy { it.matchDateTime }
    }

    fun updateMatchResult(matchId: String, homeScore: Int, awayScore: Int) {
        val index = matches.indexOfFirst { it.id == matchId }
        if (index >= 0) {
            matches[index] = matches[index].copy(
                homeScore = homeScore,
                awayScore = awayScore,
                status = MatchStatus.FINISHED
            )
            calculatePointsForMatch(matchId)
        }
    }

    // Prediction methods
    fun savePrediction(prediction: Prediction): Boolean {
        val match = matches.find { it.id == prediction.matchId }
        if (match == null || System.currentTimeMillis() >= match.matchDateTime) {
            return false // Cannot predict after match starts
        }

        val userPredictions = predictions.getOrPut(prediction.userId) { mutableListOf() }
        val existingIndex = userPredictions.indexOfFirst { it.matchId == prediction.matchId }

        if (existingIndex >= 0) {
            userPredictions[existingIndex] = prediction
        } else {
            userPredictions.add(prediction)
        }

        return true
    }

    fun getUserPredictions(userId: String): List<Prediction> {
        return predictions[userId]?.toList() ?: emptyList()
    }

    fun getPredictionForMatch(userId: String, matchId: String): Prediction? {
        return predictions[userId]?.find { it.matchId == matchId }
    }

    fun canEditPrediction(matchId: String): Boolean {
        val match = matches.find { it.id == matchId }
        return match != null && System.currentTimeMillis() < match.matchDateTime
    }

    // Scoring methods
    private fun calculatePointsForMatch(matchId: String) {
        val match = matches.find { it.id == matchId } ?: return
        if (match.homeScore == null || match.awayScore == null) return

        predictions.forEach { (userId, userPredictions) ->
            val prediction = userPredictions.find { it.matchId == matchId } ?: return@forEach

            val points = calculatePoints(
                actualHome = match.homeScore,
                actualAway = match.awayScore,
                predictedHome = prediction.homeScore,
                predictedAway = prediction.awayScore
            )

            // Update prediction with earned points
            val index = userPredictions.indexOfFirst { it.matchId == matchId }
            if (index >= 0) {
                userPredictions[index] = prediction.copy(pointsEarned = points)
            }

            // Update user's total points
            val userIndex = users.indexOfFirst { it.id == userId }
            if (userIndex >= 0) {
                val user = users[userIndex]
                users[userIndex] = user.copy(totalPoints = user.totalPoints + points)
            }
        }
    }

    private fun calculatePoints(
        actualHome: Int,
        actualAway: Int,
        predictedHome: Int,
        predictedAway: Int
    ): Int {
        // Exact score: 10 points
        if (actualHome == predictedHome && actualAway == predictedAway) {
            return 10
        }

        // Correct result (win/draw/loss) but wrong score: 7 points
        val actualResult = when {
            actualHome > actualAway -> "HOME_WIN"
            actualHome < actualAway -> "AWAY_WIN"
            else -> "DRAW"
        }
        val predictedResult = when {
            predictedHome > predictedAway -> "HOME_WIN"
            predictedHome < predictedAway -> "AWAY_WIN"
            else -> "DRAW"
        }
        if (actualResult == predictedResult) {
            return 7
        }

        // One team's score correct: 3 points
        if (actualHome == predictedHome || actualAway == predictedAway) {
            return 3
        }

        return 0
    }

    fun getRankings(): List<RankingEntry> {
        return users
            .map { user ->
                val userPredictions = predictions[user.id] ?: emptyList()
                val correctPredictions = userPredictions.count { it.pointsEarned == 10 }
                RankingEntry(
                    user = user,
                    totalPoints = user.totalPoints,
                    correctPredictions = correctPredictions,
                    rank = 0 // Will be set after sorting
                )
            }
            .sortedWith(compareByDescending<RankingEntry> { it.totalPoints }
                .thenByDescending { it.correctPredictions })
            .mapIndexed { index, entry -> entry.copy(rank = index + 1) }
    }

    private fun initializeSampleMatches() {
        // Get current date and create matches for this weekend
        val calendar = Calendar.getInstance(TimeZone.getTimeZone("Europe/London"))

        // Find next Saturday
        while (calendar.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY) {
            calendar.add(Calendar.DAY_OF_MONTH, 1)
        }

        calendar.set(Calendar.HOUR_OF_DAY, 12)
        calendar.set(Calendar.MINUTE, 30)
        calendar.set(Calendar.SECOND, 0)

        val premierLeagueTeams = listOf(
            "Arsenal", "Aston Villa", "Bournemouth", "Brentford",
            "Brighton", "Chelsea", "Crystal Palace", "Everton",
            "Fulham", "Liverpool", "Luton Town", "Manchester City",
            "Manchester United", "Newcastle", "Nottingham Forest", "Sheffield United",
            "Tottenham", "West Ham", "Wolves", "Burnley"
        )

        // Create 10 matches for the weekend
        val matchPairs = listOf(
            "Arsenal" to "Chelsea",
            "Liverpool" to "Manchester United",
            "Manchester City" to "Tottenham",
            "Newcastle" to "Brighton",
            "West Ham" to "Aston Villa"
        )

        matchPairs.forEachIndexed { index, (home, away) ->
            val matchTime = calendar.timeInMillis + (index * TimeUnit.HOURS.toMillis(2))
            matches.add(
                Match(
                    id = "match_${index + 1}",
                    homeTeam = home,
                    awayTeam = away,
                    matchDateTime = matchTime,
                    status = MatchStatus.SCHEDULED
                )
            )
        }

        // Add Sunday matches
        calendar.add(Calendar.DAY_OF_MONTH, 1)
        calendar.set(Calendar.HOUR_OF_DAY, 14)

        val sundayPairs = listOf(
            "Everton" to "Fulham",
            "Wolves" to "Brentford",
            "Crystal Palace" to "Bournemouth",
            "Burnley" to "Sheffield United",
            "Nottingham Forest" to "Luton Town"
        )

        sundayPairs.forEachIndexed { index, (home, away) ->
            val matchTime = calendar.timeInMillis + (index * TimeUnit.HOURS.toMillis(2))
            matches.add(
                Match(
                    id = "match_${index + 6}",
                    homeTeam = home,
                    awayTeam = away,
                    matchDateTime = matchTime,
                    status = MatchStatus.SCHEDULED
                )
            )
        }
    }

    companion object {
        val englishTeams = listOf(
            "Arsenal", "Aston Villa", "Bournemouth", "Brentford",
            "Brighton", "Chelsea", "Crystal Palace", "Everton",
            "Fulham", "Liverpool", "Luton Town", "Manchester City",
            "Manchester United", "Newcastle", "Nottingham Forest", "Sheffield United",
            "Tottenham", "West Ham", "Wolves", "Burnley"
        )
    }
}
