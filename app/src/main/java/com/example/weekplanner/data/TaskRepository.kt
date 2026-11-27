package com.example.weekplanner.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: TaskDao) {
    val tasks: Flow<List<Task>> = dao.getAll()

    suspend fun addTask(name: String, dayIndex: Int) {
        dao.insert(Task(name = name, isCompleted = false, dayIndex = dayIndex))
    }

    suspend fun removeTask(task: Task) = dao.delete(task)

    suspend fun completedToggle(task: Task) {
        dao.update(task.copy(isCompleted = !task.isCompleted))
    }

    suspend fun renameTask(task: Task, newName: String) {
        dao.update(task.copy(name = newName))
    }
}

