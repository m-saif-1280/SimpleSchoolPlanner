package com.msaif1280.simpleschoolplanner.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeworkViewModel : ViewModel() {
    private val _homework = MutableStateFlow<List<Task>>(emptyList())
    val homework: StateFlow<List<Task>> = _homework.asStateFlow()

    private var nextId = 1

    fun add(
        title: String,
        subjectId: Int?,
        isDone: Boolean = false,
        taskType: TaskType = TaskType.Homework,
        dueAt: Long? = null
    ) {
        val id = nextId++
        _homework.update { it + Task(id, title, subjectId, isDone, taskType, dueAt) }
    }

    fun toggleDone(id: Int, newIsDone: Boolean) {
        _homework.update { list ->
            list.map { if (it.id == id) it.copy(isDone = newIsDone) else it }
        }
    }

    fun delete(id: Int) {
        _homework.update { list -> list.filterNot { it.id == id } }
    }

    fun edit(newHomework: Task) {
        _homework.update { list ->
            list.map { if (it.id == newHomework.id) newHomework else it }
        }
    }
}