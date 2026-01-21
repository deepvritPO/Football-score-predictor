package com.footballpredictor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RulesScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "How to Play",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        RuleSection(
            title = "📝 Making Predictions",
            content = """
                • Each week, predict the final score for all upcoming matches
                • You can edit your predictions anytime before the match starts
                • Once a match begins, predictions are locked
                • All match times are shown in India Standard Time (IST)
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(16.dp))

        RuleSection(
            title = "🎯 Scoring System",
            content = """
                • Exact Score: 10 points
                  Example: You predict 2-1, result is 2-1

                • Correct Result (but wrong score): 7 points
                  Example: You predict 2-0, result is 3-1 (both home wins)

                • One Team's Score Correct: 3 points
                  Example: You predict 2-1, result is 2-3 (home score matches)

                • Wrong Prediction: 0 points
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(16.dp))

        RuleSection(
            title = "🏆 Rankings",
            content = """
                • Rankings are based on total points earned
                • In case of a tie, the player with more exact score predictions ranks higher
                • Your rank is updated after each match result
                • Compete with friends and climb the leaderboard!
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(16.dp))

        RuleSection(
            title = "⏰ Important Notes",
            content = """
                • Match times are converted from England (BST/GMT) to India (IST)
                • India is typically 4.5 to 5.5 hours ahead of England
                • Set reminders to update predictions before deadline
                • Check the app regularly for new fixtures
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(16.dp))

        RuleSection(
            title = "🎮 Tips for Success",
            content = """
                • Research team form and recent results
                • Consider home advantage
                • Watch for team news and injuries
                • Don't just predict your favorite team to win!
                • Make predictions early, but review before deadline
            """.trimIndent()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Good Luck! ⚽",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "May the best predictor win!",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Composable
fun RuleSection(title: String, content: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
