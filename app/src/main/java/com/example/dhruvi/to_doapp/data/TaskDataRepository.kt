package com.example.dhruvi.to_doapp.data

import com.example.dhruvi.to_doapp.domain.Task
import com.example.dhruvi.to_doapp.domain.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TaskDataRepository(private val dao : TaskDao): TaskRepository {
    override fun getTasks(): Flow<List<Task>> {
        return dao.getAllTasks().map { list ->
            list.map { entity ->
                Task(
                    id = entity.id,
                    title = entity.title,
                    isCompleted = entity.isCompleted,
                    start = entity.start,
                    end = entity.end,
                    duration = entity.duration,
                    often = entity.often,
                    reminderTime = entity.reminderTime,
                    description = entity.description,
                )
            }
        }
    }

    override suspend fun addTask(task: Task) {
        dao.insertTask(taskEntity(
            id = task.id,
            title = task.title,
            isCompleted = task.isCompleted,
            start = task.start,
            end = task.end,
            duration = task.duration,
            often = task.often,
            reminderTime =  task.reminderTime,
            description = task.description
        ))
    }

    override suspend fun updateTask(task: Task) {
        dao.updateTask(taskEntity(
            id = task.id,
            title = task.title,
            isCompleted = task.isCompleted,
            start = task.start,
            end = task.end,
            duration = task.duration,
            often = task.often,
            reminderTime =  task.reminderTime,
            description = task.description
        )
        )

    }

    override suspend fun deleteTask(task: Task) {
        dao.deleteTask(taskEntity(
            id = task.id,
            title = task.title,
            isCompleted = task.isCompleted,
            start = task.start,
            end = task.end,
            duration = task.duration,
            often = task.often,
            reminderTime =  task.reminderTime,
            description = task.description
        ))
    }


}