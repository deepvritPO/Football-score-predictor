package com.footballpredictor.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.footballpredictor.data.Match
import com.footballpredictor.data.Prediction
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

@Composable
fun PredictionsScreen(
    matches: List<Match>,
    userPredictions: List<Prediction>,
    userId: String,
    onSavePrediction: (String, Int, Int) -> Boolean
) {
    var showSuccessMessage by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Make Your Predictions",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Predict the score for this week's matches",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (matches.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No upcoming matches available",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(matches) { match ->
                    val prediction = userPredictions.find { it.matchId == match.id }
                    MatchPredictionCard(
                        match = match,
                        prediction = prediction,
                        onSave = { homeScore, awayScore ->
                            val success = onSavePrediction(match.id, homeScore, awayScore)
                            if (success) {
                                showSuccessMessage = true
                            }
                            success
                        }
                    )
                }
            }
        }
    }

    if (showSuccessMessage) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(2000)
            showSuccessMessage = false
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchPredictionCard(
    match: Match,
    prediction: Prediction?,
    onSave: (Int, Int) -> Boolean
) {
    var homeScore by remember { mutableStateOf(prediction?.homeScore?.toString() ?: "") }
    var awayScore by remember { mutableStateOf(prediction?.awayScore?.toString() ?: "") }
    var isEditing by remember { mutableStateOf(false) }

    val canEdit = System.currentTimeMillis() < match.matchDateTime
    val timeUntilMatch = match.matchDateTime - System.currentTimeMillis()

    // Convert England time to India time for display
    val indiaTimeZone = TimeZone.getTimeZone("Asia/Kolkata")
    val dateFormat = SimpleDateFormat("EEE, MMM dd • h:mm a", Locale.getDefault())
    dateFormat.timeZone = indiaTimeZone
    val matchTimeIndia = dateFormat.format(Date(match.matchDateTime))

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (!canEdit) MaterialTheme.colorScheme.surfaceVariant
            else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Match info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = match.homeTeam,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = match.awayTeam,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = matchTimeIndia,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "(India Time)",
                        fontSize = 10.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                    )
                }
            }

            if (timeUntilMatch > 0 && timeUntilMatch < TimeUnit.HOURS.toMillis(24)) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "⏰ Starts in ${formatTimeUntil(timeUntilMatch)}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Prediction input
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Home score
                OutlinedTextField(
                    value = homeScore,
                    onValueChange = {
                        if (it.isEmpty() || (it.toIntOrNull() != null && it.toInt() in 0..20)) {
                            homeScore = it
                            isEditing = true
                        }
                    },
                    modifier = Modifier.width(80.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    textStyle = LocalTextStyle.current.copy(
                        textAlign = TextAlign.Center,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    enabled = canEdit,
                    singleLine = true
                )

                Text(
                    text = "—",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                // Away score
                OutlinedTextField(
                    value = awayScore,
                    onValueChange = {
                        if (it.isEmpty() || (it.toIntOrNull() != null && it.toInt() in 0..20)) {
                            awayScore = it
                            isEditing = true
                        }
                    },
                    modifier = Modifier.width(80.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    textStyle = LocalTextStyle.current.copy(
                        textAlign = TextAlign.Center,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    enabled = canEdit,
                    singleLine = true
                )
            }

            if (canEdit && isEditing) {
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        val home = homeScore.toIntOrNull()
                        val away = awayScore.toIntOrNull()
                        if (home != null && away != null) {
                            if (onSave(home, away)) {
                                isEditing = false
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = homeScore.isNotEmpty() && awayScore.isNotEmpty()
                ) {
                    Text("Save Prediction")
                }
            }

            if (!canEdit) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "⛔ Match has started - predictions locked",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            if (prediction != null && prediction.pointsEarned != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Text(
                        text = "Points earned: ${prediction.pointsEarned}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

fun formatTimeUntil(millis: Long): String {
    val hours = TimeUnit.MILLISECONDS.toHours(millis)
    val minutes = TimeUnit.MILLISECONDS.toMinutes(millis) % 60

    return when {
        hours > 0 -> "${hours}h ${minutes}m"
        else -> "${minutes}m"
    }
}
