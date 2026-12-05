
package com.example.weekplanner

import android.content.Context
import com.example.weekplanner.data.AppDatabase
import com.example.weekplanner.data.PlanRepository
import com.example.weekplanner.data.SettingsRepository
import com.example.weekplanner.data.TaskRepository
import com.example.weekplanner.data.TipsRepository

class AppContainer(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    val taskRepository = TaskRepository(database.taskDao())
    val settingsRepository = SettingsRepository(context)
    val tipsRepository = TipsRepository()
    val planRepository = PlanRepository(context, database.taskDao())
}