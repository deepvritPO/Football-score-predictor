package com.footballpredictor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.footballpredictor.data.Match
import com.footballpredictor.data.Prediction
import com.footballpredictor.data.RankingEntry
import com.footballpredictor.data.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    user: User,
    matches: List<Match>,
    userPredictions: List<Prediction>,
    rankings: List<RankingEntry>,
    onSavePrediction: (String, Int, Int) -> Boolean
) {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Hello, ${user.name}!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = user.customTeamName,
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Text("⚽", fontSize = 24.sp) },
                    label = { Text("Predictions") },
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 }
                )
                NavigationBarItem(
                    icon = { Text("🏆", fontSize = 24.sp) },
                    label = { Text("Rankings") },
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 }
                )
                NavigationBarItem(
                    icon = { Text("📖", fontSize = 24.sp) },
                    label = { Text("Rules") },
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> PredictionsScreen(
                    matches = matches,
                    userPredictions = userPredictions,
                    userId = user.id,
                    onSavePrediction = onSavePrediction
                )
                1 -> RankingsScreen(
                    rankings = rankings,
                    currentUserId = user.id
                )
                2 -> RulesScreen()
            }
        }
    }
}
