package com.msaif1280.simpleschoolplanner.nav

sealed interface Pages {
    sealed interface Tasks : Pages {
        data object Main : Tasks
        data object Completed : Tasks
    }

    sealed interface Subjects : Pages {
        data object Main : Subjects
        data class AddEdit(val subjectId: Int?) : Subjects
    }
}