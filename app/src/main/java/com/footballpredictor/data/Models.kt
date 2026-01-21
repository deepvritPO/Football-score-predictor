package com.footballpredictor.data

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val favoriteTeam: String,
    val customTeamName: String,
    val totalPoints: Int = 0
)

@Serializable
data class Match(
    val id: String,
    val homeTeam: String,
    val awayTeam: String,
    val matchDateTime: Long, // Timestamp in milliseconds (England time)
    val homeScore: Int? = null,
    val awayScore: Int? = null,
    val status: MatchStatus = MatchStatus.SCHEDULED
)

enum class MatchStatus {
    SCHEDULED,
    LIVE,
    FINISHED
}

@Serializable
data class Prediction(
    val matchId: String,
    val userId: String,
    val homeScore: Int,
    val awayScore: Int,
    val timestamp: Long,
    val pointsEarned: Int? = null
)

data class RankingEntry(
    val user: User,
    val totalPoints: Int,
    val correctPredictions: Int,
    val rank: Int
)
