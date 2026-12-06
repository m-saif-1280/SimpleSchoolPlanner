package com.msaif1280.simpleschoolplanner.data.db

import androidx.room.TypeConverter
import com.msaif1280.simpleschoolplanner.data.TaskType

class TaskTypeConverter {
    @TypeConverter fun fromTaskType(value: TaskType?): String? = value?.name
    @TypeConverter fun toTaskType(value: String?): TaskType? = value?.let { TaskType.valueOf(it) }
}