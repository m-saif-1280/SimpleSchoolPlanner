package com.msaif1280.simpleschoolplanner.ui.pages

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.ui.components.GroupedTaskList
import com.msaif1280.simpleschoolplanner.ui.components.TaskListFAB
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
    var appBarMenuExpanded by remember { mutableStateOf(false) }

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
        floatingActionButton = { TaskListFAB(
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

        GroupedTaskList(
            homeworks = homeworks,
            onDeleteTask = onDeleteHomework,
            onTaskSingleClick = { task, newIsDone -> hwViewModel.toggleDone(task.id, newIsDone) },
            onTaskLongClick = onHomeworkItemLongClick,
            modifier = Modifier.fillMaxSize().padding(totalPadding)
        )
    }
}