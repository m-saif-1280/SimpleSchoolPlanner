package com.msaif1280.simpleschoolplanner.data

enum class DueBucket {
    Overdue,
    Today,
    Tomorrow,
    ThisWeek,
    Later,
    NoDueDate;

    val displayName: String get() = this
        .name
        .fold(initial = "") { buf, ch ->
            if (ch.isLowerCase() && buf.isNotEmpty()) "$buf ${ch.lowercase()}"
            else buf + ch
        }
}