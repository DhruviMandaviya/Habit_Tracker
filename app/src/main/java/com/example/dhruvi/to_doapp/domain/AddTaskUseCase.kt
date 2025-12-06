package com.example.dhruvi.to_doapp.domain

import com.example.dhruvi.to_doapp.data.Frequency

class AddTaskUseCase(private val taskRepository: TaskRepository) {

    suspend fun execute(
        title: String, description: String, start: String, end: String, duration: String, often: Frequency, reminder: String, id: Int, isCompleted: Boolean
    ) {
        taskRepository.addTask(Task(
            title = title,
            isCompleted = isCompleted,
            start = start,
            end = end,
            duration = duration,
            often = Frequency.valueOf(often.name),
            reminderTime = reminder,
            description = description,
            id = id,
        ))
    }

}