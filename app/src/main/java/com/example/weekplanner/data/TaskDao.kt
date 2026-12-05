package com.example.weekplanner.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks ORDER BY id")
    fun getAll(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE dayIndex = :dayIndex ORDER BY id")
    suspend fun getByDay(dayIndex: Int): List<Task>

    @Insert
    suspend fun insert(task: Task)

    @Update
    suspend fun update(task: Task)

    @Delete
    suspend fun delete(task: Task)
}