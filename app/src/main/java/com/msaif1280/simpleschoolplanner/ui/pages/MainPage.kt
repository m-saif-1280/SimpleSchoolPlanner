package com.msaif1280.simpleschoolplanner.ui.pages

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msaif1280.simpleschoolplanner.data.DueBucket
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType
import com.msaif1280.simpleschoolplanner.ui.components.AppFAB
import com.msaif1280.simpleschoolplanner.util.isPastToday
import com.msaif1280.simpleschoolplanner.ui.components.HomeworkItem
import com.msaif1280.simpleschoolplanner.ui.components.MinimizableGroupHeader
import com.msaif1280.simpleschoolplanner.util.bucketTasksByDueDate
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel
import kotlin.random.Random

@Composable
fun MainPage(
    modifier: Modifier = Modifier,
    onHomeworkItemLongClick: (Task) -> Unit,
    onDeleteHomework: (Task) -> Unit,
    onFABClick: () -> Unit,
    navigateToCompletedTasks: () -> Unit,
    hwViewModel: HomeworkViewModel = viewModel(),
) {
    val homeworks by hwViewModel.homework.collectAsStateWithLifecycle()
    val bucketedHomeworks = bucketTasksByDueDate(homeworks
        .filter { !(it.taskType == TaskType.Exam && it.isPastToday()) && !it.isDone }
    )
    val bucketMaximizeState: MutableMap<DueBucket, Boolean> = remember { mutableStateMapOf() }
    var appBarMenuExpanded by remember { mutableStateOf(true) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(
            title = { Text("Your tasks") },
            actions = {
                IconButton(onClick = { appBarMenuExpanded = true }) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More options"
                    )
                }

                DropdownMenu(
                    expanded = appBarMenuExpanded,
                    onDismissRequest = { appBarMenuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Completed Tasks") },
                        onClick = { navigateToCompletedTasks(); appBarMenuExpanded = false }
                    )
                }
            }
        ) },
        floatingActionButton = { AppFAB(
            onDebugButtonClick = {
                hwViewModel.add(
                    title = "Test homework",
                    subjectId = Random
                        .nextInt(0, 6)
                        .takeUnless { it == 0 }
                )
            },
            onFABClick = onFABClick
        ) },
    ) { innerPadding ->
        val totalPadding = innerPadding + PaddingValues(horizontal = 16.dp)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = totalPadding),
        ) {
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

                                SwipeToDismissBox(
                                    state = dismissState,
                                    enableDismissFromEndToStart = false,
                                    onDismiss = { onDeleteHomework(hw) },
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
                                ) {
                                    HomeworkItem(
                                        homework = hw,
                                        onSingleClick = { newIsDone ->
                                            hwViewModel.toggleDone(hw.id, newIsDone)
                                        },
                                        onLongClick = { onHomeworkItemLongClick(hw) },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}