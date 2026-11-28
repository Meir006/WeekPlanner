package com.example.weekplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weekplanner.viewmodel.BREAK_SECONDS
import com.example.weekplanner.viewmodel.PomodoroViewModel
import com.example.weekplanner.viewmodel.WORK_SECONDS

@Composable
fun PomodoroScreen(viewModel: PomodoroViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsState()

    val minutes = state.secondsLeft / 60
    val seconds = state.secondsLeft % 60
    val total = if (state.isWork) WORK_SECONDS else BREAK_SECONDS
    val progress = state.secondsLeft / total.toFloat()

    Column(modifier = Modifier.statusBarsPadding().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("Back") }
            Text("Pomodoro", style = MaterialTheme.typography.headlineMedium)
        }

        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (state.isWork) "Focus" else "Break",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "%02d:%02d".format(minutes, seconds),
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.padding(vertical = 16.dp)
            )

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.padding(top = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = {
                    if (state.isRunning) viewModel.pause() else viewModel.start()
                }) {
                    Text(if (state.isRunning) "Pause" else "Start")
                }
                OutlinedButton(onClick = { viewModel.reset() }) {
                    Text("Reset")
                }
            }

            Text(
                text = "Completed sessions: ${state.sessions}",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 24.dp)
            )
        }
    }
}