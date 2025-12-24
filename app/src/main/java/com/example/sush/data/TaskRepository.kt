package com.example.sush.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    fun getTasksForEmployee(email: String): Flow<List<Task>> {
        return taskDao.getTasksForEmployee(email)
    }

    suspend fun insert(task: Task) {
        taskDao.insert(task)
    }
}
