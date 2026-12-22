package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.msaif1280.simpleschoolplanner.data.DueBucket
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType
import com.msaif1280.simpleschoolplanner.util.bucketTasksByDueDate
import com.msaif1280.simpleschoolplanner.util.isPastToday

@Composable
fun GroupedTaskList(
    homeworks: List<Task>,
    onDeleteTask: (Task) -> Unit,
    onTaskSingleClick: (Task, Boolean) -> Unit,
    onTaskLongClick: (Task) -> Unit,
    modifier: Modifier = Modifier,
    swipeToDeleteEnabled: Boolean = true
) {
    val bucketedHomeworks = bucketTasksByDueDate(homeworks
        .filter { !(it.taskType == TaskType.Exam && it.isPastToday()) && !it.isDone }
    )
    val bucketMaximizeState: MutableMap<DueBucket, Boolean> = remember { mutableStateMapOf() }

    Box(modifier = modifier) {
        if (bucketedHomeworks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "You haven't added\nany tasks!",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                bucketedHomeworks.forEach { (bucket, tasks) ->
                    val maximized = bucketMaximizeState[bucket] ?: true

                    item(key = "header_${bucket.name}") {
                        MinimizableGroupHeader(
                            title = bucket.displayName,
                            maximized = maximized,
                            onClick = {
                                val current = bucketMaximizeState[bucket] ?: true
                                bucketMaximizeState[bucket] = !current
                            },
                            modifier = Modifier.padding(top = 8.dp, bottom = 2.dp)
                        )
                    }

                    if (maximized) {
                        items(items = tasks, key = { hw -> hw.id }) { hw ->
                            val dismissState = rememberSwipeToDismissBoxState()
                            @Composable fun taskItem() = HomeworkItem(
                                homework = hw,
                                onSingleClick = { onTaskSingleClick(hw, it) },
                                onLongClick = { onTaskLongClick(hw) },
                                modifier = Modifier.fillMaxWidth()
                            )

                            if (swipeToDeleteEnabled) {
                                SwipeToDismissBox(
                                    state = dismissState,
                                    enableDismissFromEndToStart = false,
                                    onDismiss = { onDeleteTask(hw) },
                                    backgroundContent = {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .clip(MaterialTheme.shapes.medium)
                                                .background(MaterialTheme.colorScheme.errorContainer),
                                            contentAlignment = Alignment.CenterStart
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Delete homework",
                                                modifier = Modifier.padding(start = 16.dp)
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(MaterialTheme.shapes.medium)
                                ) { taskItem() }
                            } else { taskItem() }
                        }
                    }
                }
            }
        }
    }
}