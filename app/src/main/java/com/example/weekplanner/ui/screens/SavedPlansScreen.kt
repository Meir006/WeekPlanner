package com.example.weekplanner.ui.screens

import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.weekplanner.viewmodel.PlanViewModel

@Composable
fun SavedPlansScreen(viewModel: PlanViewModel, onBack: () -> Unit) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    var exportName by rememberSaveable { mutableStateOf<String?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        val name = exportName
        if (uri != null && name != null) viewModel.exportPlan(name, uri)
    }

    LaunchedEffect(Unit) { viewModel.loadPlans() }

    LaunchedEffect(state.message) {
        state.message?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            viewModel.clearMessage()
        }
    }

    Column(modifier = Modifier.statusBarsPadding().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("Back") }
            Text("Saved plans", style = MaterialTheme.typography.headlineMedium)
        }

        if (state.plans.isEmpty()) {
            Text("No saved plans")
        }

        LazyColumn {
            items(state.plans, key = { it }) { name ->
                Card(
                    onClick = { viewModel.togglePlan(name) },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = name.removeSuffix(".json"),
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(onClick = {
                                exportName = name
                                exportLauncher.launch(name)
                            }) { Text("Export") }
                        }

                        if (state.openedName == name) {
                            state.openedTasks.forEach { task ->
                                Text((if (task.isCompleted) "✓ " else "□ ") + task.name)
                            }
                        }
                    }
                }
            }
        }
    }
}