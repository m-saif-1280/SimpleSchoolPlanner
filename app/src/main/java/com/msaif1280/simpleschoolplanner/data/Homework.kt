package com.msaif1280.simpleschoolplanner.data

data class Homework(
    val id: Int,
    val title: String,
    val subjectId: Int?,
    val isDone: Boolean = false
)
