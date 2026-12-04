package com.msaif1280.simpleschoolplanner.data

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val dueDateFormatter = DateTimeFormatter.ofPattern("EEE, d MMM")

data class Task(
    val id: Int,
    val title: String,
    val subjectId: Int?,
    val isDone: Boolean = false,
    val taskType: TaskType = TaskType.Homework,
    val dueAt: Long? = null
) {
    fun displayDate(): String? {
        return if (this.dueAt != null) {
            Instant.ofEpochMilli(this.dueAt)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
                .format(dueDateFormatter)
        } else null
    }
}
