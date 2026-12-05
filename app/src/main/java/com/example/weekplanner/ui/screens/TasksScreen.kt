package com.example.weekplanner.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weekplanner.data.Task
import com.example.weekplanner.data.weekDays
import com.example.weekplanner.ui.components.TaskItem
import com.example.weekplanner.viewmodel.PlanViewModel
import com.example.weekplanner.viewmodel.TaskViewModel
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

@Composable
fun TasksScreen(
    dayIndex: Int,
    viewModel: TaskViewModel,
    planViewModel: PlanViewModel,
    onBack: () -> Unit
) {
    val tasks by viewModel.tasks.collectAsState()

    val planState by planViewModel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(planState.message) {
        planState.message?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            planViewModel.clearMessage()
        }
    }

    var text by rememberSaveable { mutableStateOf("") }
    var editingTask by remember { mutableStateOf<Task?>(null) }
    var editText by remember { mutableStateOf("") }

    val importDayLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) planViewModel.importDay(dayIndex, uri)
    }

    Column(modifier = Modifier.statusBarsPadding().padding(16.dp)) {

        TextButton(onClick = onBack) {
            Text("Back")
        }

        Text(weekDays[dayIndex])

        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Task name") }
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    viewModel.addTask(dayIndex, text)
                    text = ""
                },
                enabled = text.isNotBlank()
            ) {
                Text("Add")
            }
        }

        LazyColumn {
            items(tasks.filter { it.dayIndex == dayIndex }) { task ->
                TaskItem(
                    task = task,
                    onDelete = { viewModel.removeTask(task) },
                    onToggle = { viewModel.completedToggle(task) },
                    onEdit = {
                        editingTask = task
                        editText = task.name
                    }
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { importDayLauncher.launch(arrayOf("*/*")) }) {
                Text("Import day")
            }

            OutlinedButton(onClick = { planViewModel.savePlan(dayIndex) }) {
                Text("Save plan")
            }
        }
    }

    editingTask?.let { task ->
        AlertDialog(
            onDismissRequest = { editingTask = null },
            title = { Text("Edit task") },
            text = {
                TextField(
                    value = editText,
                    onValueChange = { editText = it }
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.renameTask(task, editText)
                    editingTask = null
                }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingTask = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}