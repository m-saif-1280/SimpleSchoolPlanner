package com.msaif1280.simpleschoolplanner.util

import com.msaif1280.simpleschoolplanner.data.Task
import java.time.Instant
import java.time.ZoneId

fun Task.isPastToday(
    zoneId: ZoneId = ZoneId.systemDefault(),
    nowInstant: Instant = Instant.now()
): Boolean {
    val today = nowInstant.atZone(zoneId).toLocalDate()
    return Instant
        .ofEpochMilli(this.dueAt ?: return false)
        .atZone(zoneId)
        .toLocalDate()
        .isBefore(today)
}
