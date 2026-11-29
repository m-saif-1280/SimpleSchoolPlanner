package com.msaif1280.simpleschoolplanner.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import com.msaif1280.simpleschoolplanner.data.Homework
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeworkViewModel : ViewModel() {
    private val _homework = MutableStateFlow<List<Homework>>(emptyList())
    val homework: StateFlow<List<Homework>> = _homework.asStateFlow()

    private var nextId = 1

    fun add(title: String, subject: String, isDone: Boolean = false) {
        val id = nextId++
        _homework.update { it + Homework(id, title, subject, isDone) }
    }

    fun toggleDone(id: Int, newIsDone: Boolean) {
        _homework.update { list ->
            list.map { if (it.id == id) it.copy(isDone = newIsDone) else it }
        }
    }

    fun delete(id: Int) {
        _homework.update { list -> list.filterNot { it.id == id } }
    }

    fun edit(id: Int, newHomework: Homework) {
        _homework.update { list ->
            list.map { if (it.id == id) newHomework.copy(id = id) else it }
        }
    }
}