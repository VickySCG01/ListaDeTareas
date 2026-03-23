package com.santacruz.listadetareas.data

import kotlinx.coroutines.flow.Flow
import com.santacruz.listadetareas.domain.Task

interface TaskRepository {
    fun getTasks(): Flow<List<Task>>
    suspend fun addTask(task: Task)
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)
}