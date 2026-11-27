
package com.example.weekplanner.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weekplanner.data.Task
import com.example.weekplanner.data.weekDays
import com.example.weekplanner.ui.components.TaskItem
import com.example.weekplanner.viewmodel.TaskViewModel

@Composable
fun TasksScreen(
    dayIndex: Int,
    viewModel: TaskViewModel,
    onBack: () -> Unit
) {
    val tasks by viewModel.tasks.collectAsState()

    var text by remember { mutableStateOf("") }
    var editingTask by remember { mutableStateOf<Task?>(null) }
    var editText by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        TextButton(onClick = onBack) {
            Text("Back")
        }

        Text(weekDays[dayIndex])

        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Task name") }
        )

        Button(onClick = {
            viewModel.addTask(dayIndex, text)
            text = ""
        }) {
            Text("Add")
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
