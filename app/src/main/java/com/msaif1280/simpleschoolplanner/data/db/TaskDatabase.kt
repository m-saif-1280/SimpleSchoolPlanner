package com.msaif1280.simpleschoolplanner.data.db

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TaskEntity::class, SubjectEntity::class],
    autoMigrations = [AutoMigration(from = 1, to = 2)],
    version = 2
)
abstract class TaskDatabase: RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun subjDao(): SubjectDao
}