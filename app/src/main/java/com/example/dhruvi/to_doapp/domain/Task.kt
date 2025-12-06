package com.example.dhruvi.to_doapp.domain

import com.example.dhruvi.to_doapp.data.Frequency


data class Task(
    val id: Int,
    val title: String,
    val start: String,
    val end: String,
    val duration: String,
    val often : Frequency,
    val reminderTime: String,
    val description: String,
    val isCompleted: Boolean
)
