package com.santacruz.listadetareas.data.repository

import com.santacruz.listadetareas.data.TaskDao
import com.santacruz.listadetareas.data.TaskEntity
import com.santacruz.listadetareas.domain.Task
import com.santacruz.listadetareas.domain.TaskRepository

class TaskRepositorylmpl(
    private val dao: TaskDao
) : TaskRepository {
    override suspend fun getTasks(): List<Task> {
        return dao.getTasks().map {
            Task(
                id = it.id,
                title = it.title,
                description = it.description,
                isDone = it.isDone
            )
        }
    }
    override suspend fun addTask(task: Task) {
        dao.insertTask(
            TaskEntity(
                title = task.title,
                description = task.description,
                isDone = task.isDone
            )
        )
    }
    override suspend fun updateTask(task: Task) {
        dao.insertTask(
            TaskEntity(
                title = task.title,
                description = task.description,
                isDone = task.isDone
            )
        )
    }
    override suspend fun deleteTask(task: Task) {
        dao.insertTask(
            TaskEntity(
                title = task.title,
                description = task.description,
                isDone = task.isDone
            )
        )
    }
}