package com.msaif1280.simpleschoolplanner.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.StateFlow
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType
import com.msaif1280.simpleschoolplanner.data.db.TaskDao
import com.msaif1280.simpleschoolplanner.data.db.TaskEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId

class HomeworkViewModel(private val taskDao: TaskDao) : ViewModel() {
    val homework: StateFlow<List<Task>> = taskDao
        .getAllTasks()
        .map { entities -> entities.map { it.toTask() } }
        .stateIn(
            scope = this.viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val doneTasks = taskDao
        .getAllTasks()
        .map { entities -> entities
            .map {it.toTask()}
            .filter { task ->
                val dueDate = task.dueAt?.let {
                    Instant
                        .ofEpochMilli(it)
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate()
                }
                val today = Instant.now().atZone(ZoneId.systemDefault()).toLocalDate()

                (dueDate != null
                        && task.taskType == TaskType.Exam && dueDate.isBefore(today))
                        || task.isDone
            }
        }
        .stateIn(
            scope = this.viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    fun add(
        title: String,
        subjectId: Int?,
        isDone: Boolean = false,
        taskType: TaskType = TaskType.Homework,
        dueAt: Long? = null
    ) = this.viewModelScope.launch {
        taskDao.insertTask(TaskEntity(
            title = title,
            subjectId = subjectId,
            isDone = isDone,
            taskType = taskType,
            dueAt = dueAt
        ))
    }

    fun toggleDone(id: Int, newIsDone: Boolean) = this.viewModelScope.launch {
        taskDao.getTaskById(id)?.let { task -> taskDao.updateTask(task.copy(isDone = newIsDone)) }
    }

    fun delete(id: Int) = this.viewModelScope.launch { taskDao.deleteTaskById(id) }

    fun edit(newHomework: Task) = this.viewModelScope.launch {
        taskDao.updateTask(TaskEntity(newHomework))
    }

    fun deleteCompleted() = this.viewModelScope.launch { taskDao.deleteCompletedTasks() }

    /**
     * Count the number of tasks that satisfy a predicate
     * @param predicate The lambda function to check against, e.g. `{ taskType == TaskType.Exam }`
     */
    fun countTasksAsState(predicate: Task.() -> Boolean): StateFlow<Int> = homework
        .map { list -> list.count { it.predicate() } }
        .stateIn(
            scope = this.viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    fun countTasks(predicate: Task.() -> Boolean): Int = homework.value.count { it.predicate() }
}