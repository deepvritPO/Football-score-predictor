package com.footballpredictor

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.footballpredictor.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

enum class Screen {
    LOGIN,
    TEAM_SELECTION,
    MAIN
}

data class UiState(
    val screen: Screen = Screen.LOGIN,
    val currentUser: User? = null,
    val matches: List<Match> = emptyList(),
    val userPredictions: List<Prediction> = emptyList(),
    val rankings: List<RankingEntry> = emptyList()
)

class MainViewModel(context: Context) : ViewModel() {

    private val repository = FootballRepository(context)

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var pendingName: String? = null
    private var pendingEmail: String? = null

    init {
        viewModelScope.launch {
            repository.getUserFlow().collect { user ->
                if (user != null) {
                    _uiState.update { it.copy(currentUser = user, screen = Screen.MAIN) }
                    loadData(user.id)
                }
            }
        }

        // Load matches
        _uiState.update { it.copy(matches = repository.getUpcomingMatches()) }
    }

    fun handleLogin(name: String, email: String) {
        val existingUser = repository.getUserByEmail(email)
        if (existingUser != null) {
            // User exists, log them in
            viewModelScope.launch {
                repository.saveUser(existingUser)
                _uiState.update { it.copy(currentUser = existingUser, screen = Screen.MAIN) }
                loadData(existingUser.id)
            }
        } else {
            // New user, proceed to team selection
            pendingName = name
            pendingEmail = email
            _uiState.update { it.copy(screen = Screen.TEAM_SELECTION) }
        }
    }

    fun completeSetup(favoriteTeam: String, customTeamName: String) {
        val name = pendingName ?: return
        val email = pendingEmail ?: return

        val newUser = User(
            id = UUID.randomUUID().toString(),
            name = name,
            email = email,
            favoriteTeam = favoriteTeam,
            customTeamName = customTeamName,
            totalPoints = 0
        )

        viewModelScope.launch {
            repository.saveUser(newUser)
            _uiState.update { it.copy(currentUser = newUser, screen = Screen.MAIN) }
            loadData(newUser.id)
        }

        pendingName = null
        pendingEmail = null
    }

    private fun loadData(userId: String) {
        viewModelScope.launch {
            val predictions = repository.getUserPredictions(userId)
            val rankings = repository.getRankings()

            _uiState.update {
                it.copy(
                    userPredictions = predictions,
                    rankings = rankings,
                    matches = repository.getUpcomingMatches()
                )
            }
        }
    }

    fun savePrediction(matchId: String, homeScore: Int, awayScore: Int): Boolean {
        val user = _uiState.value.currentUser ?: return false

        val prediction = Prediction(
            matchId = matchId,
            userId = user.id,
            homeScore = homeScore,
            awayScore = awayScore,
            timestamp = System.currentTimeMillis()
        )

        val success = repository.savePrediction(prediction)
        if (success) {
            loadData(user.id)
        }
        return success
    }
}

class MainViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
