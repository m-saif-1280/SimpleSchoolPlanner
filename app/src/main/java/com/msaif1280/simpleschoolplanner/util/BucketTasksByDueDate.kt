package com.msaif1280.simpleschoolplanner.util

import com.msaif1280.simpleschoolplanner.data.DueBucket
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType
import java.time.Instant
import java.time.ZoneId

fun bucketTasksByDueDate(
    tasks: List<Task>,
    zoneId: ZoneId = ZoneId.systemDefault(),
    nowInstant: Instant = Instant.now()
): Map<DueBucket , List<Task>> {
    val today = nowInstant.atZone(zoneId).toLocalDate()
    val tomorrow = today.plusDays(1)
    val weekWindowEnd = today.plusDays(6)

    val grouped = tasks.groupBy { task ->
        val dueMillis = task.dueAt ?: return@groupBy DueBucket.NoDueDate
        val dueDate = Instant.ofEpochMilli(dueMillis).atZone(zoneId).toLocalDate()

        when {
            dueDate.isBefore(today) && task.taskType != TaskType.Exam -> DueBucket.Overdue
            dueDate == today -> DueBucket.Today
            dueDate == tomorrow -> DueBucket.Tomorrow
            dueDate.isBefore(weekWindowEnd) -> DueBucket.ThisWeek
            else -> DueBucket.Later
        }
    }

    return DueBucket.entries
        .mapNotNull { bucket -> grouped[bucket]?.let { bucket to it } }
        .toMap()
}