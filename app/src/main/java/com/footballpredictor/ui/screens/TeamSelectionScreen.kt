package com.footballpredictor.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.footballpredictor.data.FootballRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamSelectionScreen(
    onComplete: (String, String) -> Unit
) {
    var selectedTeam by remember { mutableStateOf<String?>(null) }
    var customTeamName by remember { mutableStateOf("") }
    var teamNameError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Choose Your Team",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Select your favorite Premier League team",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(FootballRepository.englishTeams) { team ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { selectedTeam = team },
                    colors = CardDefaults.cardColors(
                        containerColor = if (selectedTeam == team)
                            MaterialTheme.colorScheme.primaryContainer
                        else
                            MaterialTheme.colorScheme.surface
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedTeam == team,
                            onClick = { selectedTeam = team }
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = team,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = customTeamName,
            onValueChange = {
                customTeamName = it
                teamNameError = false
            },
            label = { Text("Your Custom Team Name") },
            placeholder = { Text("e.g., The Predictors") },
            isError = teamNameError,
            supportingText = if (teamNameError) {
                { Text("Team name is required") }
            } else null,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                when {
                    selectedTeam == null -> {
                        // Show toast or error
                    }
                    customTeamName.isBlank() -> teamNameError = true
                    else -> onComplete(selectedTeam!!, customTeamName.trim())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = selectedTeam != null
        ) {
            Text("Complete Setup", fontSize = 16.sp)
        }
    }
}
