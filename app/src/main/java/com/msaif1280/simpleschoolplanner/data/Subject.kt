package com.msaif1280.simpleschoolplanner.data

import androidx.compose.ui.graphics.Color

data class Subject(
    val id: Int,
    val name: String,
    val color: Color
) {
    // TODO: Replace with user list of subjects once persistent storage (room) is added
    companion object {
        val subjects: List<Subject> = listOf(
            Subject(id = 1, name = "English", color = Color(0xFFDE3163)),
            Subject(id = 2, name = "Maths", color = Color(0xFF0070BB)),
            Subject(id = 3, name = "Urdu", color = Color(0xFF960118)),
            Subject(id = 4, name = "Science", color = Color(0xFF00563B)),
            Subject(id = 5, name = "Sports", color = Color(0xFF848484))
        )

        fun find(id: Int?): Subject? = subjects.find { it.id == id }
    }
}
