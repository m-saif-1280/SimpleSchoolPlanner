package com.msaif1280.simpleschoolplanner.data

data class Task(
    val id: Int,
    val title: String,
    val subjectId: Int?,
    val isDone: Boolean = false,
    val taskType: TaskType = TaskType.Homework,
    val dueAt: Long? = null
)
