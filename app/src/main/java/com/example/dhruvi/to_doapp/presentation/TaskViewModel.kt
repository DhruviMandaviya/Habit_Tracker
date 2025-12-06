package com.example.dhruvi.to_doapp.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.dhruvi.to_doapp.data.TaskDataRepository
import com.example.dhruvi.to_doapp.data.TaskDatabase
import com.example.dhruvi.to_doapp.domain.AddTaskUseCase
import com.example.dhruvi.to_doapp.domain.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

open class TaskViewModel(application: Application): AndroidViewModel(application) {

  private  val db= Room.databaseBuilder(
        application,
        TaskDatabase::class.java,
        "task_db"
    ).build()

    private val taskReporter= TaskDataRepository(db.taskDao())

    private val addUseCase= AddTaskUseCase(taskReporter)

    open val tasks = taskReporter.getTasks().stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )

    fun addTask(task: Task)
    {
        viewModelScope.launch {
            addUseCase.execute(
                title = task.title,
                description = task.description,
                isCompleted = task.isCompleted,
                start = task.start,
                end = task.end,
                duration = task.duration,
                often = task.often,
                reminder = task.reminderTime,
                id = task.id,
            )
        }
    }

    fun toggleTaskDone(task: Task)
    {
        viewModelScope.launch {
            taskReporter.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun editTask(task: Task, newTitle: String)
    {
        viewModelScope.launch {
            if (newTitle.isNotBlank())
            taskReporter.updateTask(task.copy(title = newTitle))
        }

    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskReporter.deleteTask(task)

        }
    }
}