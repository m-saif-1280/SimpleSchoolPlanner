package com.msaif1280.simpleschoolplanner.data.db

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subjectId: Int?,
    val isDone: Boolean = false,
    val taskType: TaskType = TaskType.Homework,
    val dueAt: Long? = null
) {
    @Ignore
    constructor(task: Task) : this(task.id, task.title, task.subjectId, task.isDone, task.taskType, task.dueAt)
    fun toTask(): Task = Task(id, title, subjectId, isDone, taskType, dueAt)
}
