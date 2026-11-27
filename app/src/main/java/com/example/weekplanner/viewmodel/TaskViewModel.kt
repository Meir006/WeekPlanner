package com.example.weekplanner.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.weekplanner.WeekPlannerApp
import com.example.weekplanner.data.SettingsRepository
import com.example.weekplanner.data.Task
import com.example.weekplanner.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(
    private val repository: TaskRepository,
    private val settings: SettingsRepository
) : ViewModel() {

    val tasks: StateFlow<List<Task>> = repository.tasks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val isDark: StateFlow<Boolean> = settings.isDark
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    fun setDark(value: Boolean) {
        viewModelScope.launch { settings.setDark(value) }
    }

    fun addTask(dayIndex: Int, name: String) {
        if (name.isNotBlank()) {
            viewModelScope.launch { repository.addTask(name.trim(), dayIndex) }
        }
    }

    fun removeTask(task: Task) {
        viewModelScope.launch { repository.removeTask(task) }
    }

    fun completedToggle(task: Task) {
        viewModelScope.launch { repository.completedToggle(task) }
    }

    fun renameTask(task: Task, newName: String) {
        if (newName.isNotBlank()) {
            viewModelScope.launch { repository.renameTask(task, newName.trim()) }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as WeekPlannerApp
                TaskViewModel(app.container.taskRepository, app.container.settingsRepository)
            }
        }
    }
}