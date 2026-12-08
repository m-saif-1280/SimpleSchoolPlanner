package com.msaif1280.simpleschoolplanner.util

import com.msaif1280.simpleschoolplanner.data.DueBucket
import com.msaif1280.simpleschoolplanner.data.Task
import java.time.Instant
import java.time.ZoneId

fun bucketTaskByDueDate(
    task: Task,
    zoneId: ZoneId = ZoneId.systemDefault(),
    nowInstant: Instant = Instant.now()
): DueBucket {
    val today = nowInstant.atZone(zoneId).toLocalDate()
    val tomorrow = today.plusDays(1)
    val weekWindowEnd = today.plusDays(7)

    val dueDate = Instant
        .ofEpochMilli(task.dueAt ?: return DueBucket.NoDueDate)
        .atZone(zoneId)
        .toLocalDate()

    return when {
        dueDate.isBefore(today) -> DueBucket.Overdue
        dueDate == today -> DueBucket.Today
        dueDate == tomorrow -> DueBucket.Tomorrow
        dueDate.isBefore(weekWindowEnd) -> DueBucket.ThisWeek
        else -> DueBucket.Later
    }
}