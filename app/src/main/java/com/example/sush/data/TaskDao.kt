package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: Task)

    @Query("SELECT * FROM tasks ORDER BY dueDate DESC")
    fun getAllTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE assignedToEmail = :email ORDER BY dueDate DESC")
    fun getTasksForEmployee(email: String): Flow<List<Task>>

    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()
}
