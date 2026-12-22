package com.msaif1280.simpleschoolplanner.viewmodels

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.msaif1280.simpleschoolplanner.data.Subject
import com.msaif1280.simpleschoolplanner.data.db.SubjectDao
import com.msaif1280.simpleschoolplanner.data.db.SubjectEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SubjectsViewModel(private val subjDao: SubjectDao) : ViewModel() {
    val subjects = subjDao
        .getAllSubjects()
        .map { entities -> entities.map { it.toSubject() } }
        .stateIn(
            scope = this.viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = emptyList()
        )

    fun add(name: String, color: Color) = this.viewModelScope.launch {
        subjDao.insertSubject(SubjectEntity(name = name, color = color.toArgb().toLong()))
    }

    fun delete(subject: Subject) = this.viewModelScope.launch {
        subjDao.deleteSubjects(SubjectEntity(subject))
    }

    fun update(subject: Subject) = this.viewModelScope.launch {
        subjDao.updateSubject(SubjectEntity(subject))
    }
}