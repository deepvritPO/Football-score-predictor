package com.footballpredictor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.footballpredictor.ui.screens.*
import com.footballpredictor.ui.theme.FootballPredictorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FootballPredictorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: MainViewModel = viewModel(
                        factory = MainViewModelFactory(applicationContext)
                    )
                    FootballPredictorApp(viewModel)
                }
            }
        }
    }
}

@Composable
fun FootballPredictorApp(viewModel: MainViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState.screen) {
        Screen.LOGIN -> {
            LoginScreen(
                onLogin = { name, email ->
                    viewModel.handleLogin(name, email)
                }
            )
        }
        Screen.TEAM_SELECTION -> {
            TeamSelectionScreen(
                onComplete = { favoriteTeam, customTeamName ->
                    viewModel.completeSetup(favoriteTeam, customTeamName)
                }
            )
        }
        Screen.MAIN -> {
            uiState.currentUser?.let { user ->
                MainScreen(
                    user = user,
                    matches = uiState.matches,
                    userPredictions = uiState.userPredictions,
                    rankings = uiState.rankings,
                    onSavePrediction = { matchId, homeScore, awayScore ->
                        viewModel.savePrediction(matchId, homeScore, awayScore)
                    }
                )
            }
        }
    }
}
