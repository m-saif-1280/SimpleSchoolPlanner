package com.msaif1280.simpleschoolplanner.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private val dueDateFormatter = DateTimeFormatter.ofPattern("EEE, d MMM")

fun Long.toDisplayDate(): String {
    return Instant.ofEpochMilli(this)
            .atZone(ZoneId.systemDefault())
            .toLocalDate()
            .format(dueDateFormatter)
}

fun LocalDate.toEpochMillis(): Long {
    return this
        .atTime(23, 59, 59)
        .atZone(ZoneId.systemDefault())
        .toInstant()
        .toEpochMilli()
}