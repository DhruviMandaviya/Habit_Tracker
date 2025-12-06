package com.example.dhruvi.to_doapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey


enum class Frequency(val label: String) {
    Once("Once"),
    Daily("Daily"),
    Weekly("Weekly"),
    Monthly("Monthly"),
    Yearly("Yearly")
}
@Entity(tableName = "task_table")
data class taskEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var title: String = "",
    val start: String = "",
    val end: String="",
    val duration: String="",
    val often : Frequency = Frequency.Once,
    val reminderTime: String="",
    val description: String="",
    val isCompleted: Boolean
)

