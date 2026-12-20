package com.msaif1280.simpleschoolplanner.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.msaif1280.simpleschoolplanner.data.TaskType
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("select * from tasks order by id desc") fun getAllTasks(): Flow<List<TaskEntity>>
    @Query("delete from tasks where id = :id") suspend fun deleteTaskById(id: Int)
    @Query("select * from tasks where id = :id") suspend fun getTaskById(id: Int): TaskEntity?
    @Query(
        """
        delete from tasks 
        where
            (
                dueAt is not null 
                and taskType = :examTaskType
                and dueAt < :nowInstantEpoch
            )
            or isDone = 1
    """
    ) suspend fun deleteCompletedTasks(
        nowInstantEpoch: Long?,
        examTaskType: TaskType = TaskType.Exam
    )
    @Insert suspend fun insertTask(task: TaskEntity): Long
    @Update suspend fun updateTask(task: TaskEntity)
}