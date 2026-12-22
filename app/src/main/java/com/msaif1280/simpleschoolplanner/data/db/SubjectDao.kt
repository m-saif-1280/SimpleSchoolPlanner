package com.msaif1280.simpleschoolplanner.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectDao {
    @Query("select * from subjects") fun getAllSubjects(): Flow<List<SubjectEntity>>
    @Query("select * from subjects where id = :id") fun getSubjectById(id: Int): Flow<SubjectEntity?>

    @Insert suspend fun insertSubject(subject: SubjectEntity)
    @Delete suspend fun deleteSubjects(vararg subjects: SubjectEntity)
    @Update suspend fun updateSubject(newSubject: SubjectEntity)
}