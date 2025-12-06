package com.example.dhruvi.to_doapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [taskEntity::class], version = 1, exportSchema = false)
abstract class TaskDatabase: RoomDatabase() {

    abstract fun taskDao(): TaskDao
}