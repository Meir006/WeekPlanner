package com.example.weekplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weekplanner.viewmodel.TipsViewModel

@Composable
fun TipsScreen(viewModel: TipsViewModel, onBack: () -> Unit) {
    LaunchedEffect(Unit) { viewModel.load() }
    val state by viewModel.state.collectAsState()
    val error = state.error

    Column(modifier = Modifier.statusBarsPadding().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("Back") }
            Text("Tips", style = MaterialTheme.typography.headlineMedium)
        }

        when {
            state.isLoading -> CircularProgressIndicator()

            error != null -> Column {
                Text(error, color = MaterialTheme.colorScheme.error)
                Button(onClick = { viewModel.load() }) { Text("Retry") }
            }

            state.tips.isEmpty() -> Text("No tips yet")

            else -> LazyColumn {
                items(state.tips) { tip ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(tip.title, style = MaterialTheme.typography.titleMedium)
                            Text(tip.text, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
        }
    }
}