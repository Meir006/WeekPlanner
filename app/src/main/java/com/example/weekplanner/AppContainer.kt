package com.example.weekplanner

import android.content.Context
import com.example.weekplanner.data.AppDatabase
import com.example.weekplanner.data.SettingsRepository
import com.example.weekplanner.data.TaskRepository

class AppContainer(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    val taskRepository = TaskRepository(database.taskDao())
    val settingsRepository = SettingsRepository(context)
}