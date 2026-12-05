package com.example.weekplanner.data

import android.content.Context
import android.net.Uri
import java.io.File
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class PlanRepository(private val context: Context, private val dao: TaskDao) {

    private fun fileName(dayIndex: Int) = "plan_${weekDays[dayIndex].lowercase()}.json"

    // false, если в этом дне нет задач
    suspend fun savePlan(dayIndex: Int): Boolean = withContext(Dispatchers.IO) {
        val tasks = dao.getByDay(dayIndex)
        if (tasks.isEmpty()) return@withContext false
        File(context.filesDir, fileName(dayIndex)).writeText(Json.encodeToString(tasks))
        true
    }

    // имена сохранённых планов в порядке дней недели
    suspend fun listPlans(): List<String> = withContext(Dispatchers.IO) {
        weekDays.indices
            .map { fileName(it) }
            .filter { File(context.filesDir, it).exists() }
    }

    suspend fun readPlan(name: String): List<Task> = withContext(Dispatchers.IO) {
        Json.decodeFromString<List<Task>>(File(context.filesDir, name).readText())
    }

    suspend fun exportPlan(name: String, uri: Uri) = withContext(Dispatchers.IO) {
        val text = File(context.filesDir, name).readText()
        val stream = context.contentResolver.openOutputStream(uri, "wt")
            ?: throw IOException("Cannot open file")
        stream.use { it.write(text.toByteArray()) }
    }
}