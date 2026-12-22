package com.msaif1280.simpleschoolplanner.data.db

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.fromColorLong
import androidx.compose.ui.graphics.toArgb
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.msaif1280.simpleschoolplanner.data.Subject

@Entity(tableName = "subjects")
data class SubjectEntity (
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val color: Long
) {
    @Ignore constructor(subj: Subject) : this(subj.id, subj.name, subj.color.toArgb().toLong())
    fun toSubject(): Subject = Subject(id, name, Color.fromColorLong(color))
}