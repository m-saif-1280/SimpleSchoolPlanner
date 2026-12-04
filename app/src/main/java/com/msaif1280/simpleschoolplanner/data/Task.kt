package com.msaif1280.simpleschoolplanner.data

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

data class Task(
    val id: Int,
    val title: String,
    val subjectId: Int?,
    val isDone: Boolean = false,
    val taskType: TaskType = TaskType.Homework,
    val dueAt: Long? = null
)