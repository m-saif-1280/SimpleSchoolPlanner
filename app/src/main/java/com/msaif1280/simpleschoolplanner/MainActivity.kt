package com.msaif1280.simpleschoolplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.room.Room
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.db.TaskDatabase
import com.msaif1280.simpleschoolplanner.ui.components.AppFAB
import com.msaif1280.simpleschoolplanner.ui.components.ApplicationTopBar
import com.msaif1280.simpleschoolplanner.ui.dialogs.AddOrEditHomeworkDialog
import com.msaif1280.simpleschoolplanner.ui.dialogs.DeleteCompletedTasksDialog
import com.msaif1280.simpleschoolplanner.ui.pages.MainPage
import com.msaif1280.simpleschoolplanner.ui.theme.SimpleSchoolPlannerTheme
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel
import kotlinx.coroutines.launch
import kotlin.getValue
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    private val hwDb by lazy {
        Room.databaseBuilder(
            context = this.applicationContext,
            klass = TaskDatabase::class.java,
            name = "school_planner.db"
        ).build()
    }
    private val hwViewModel: HomeworkViewModel by viewModels() {
        viewModelFactory {
            initializer { HomeworkViewModel(hwDb.taskDao()) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleSchoolPlannerTheme {
                val coroutineScope = rememberCoroutineScope()
                val snackbarHostState = remember { SnackbarHostState() }
                var addingNewHomework by remember { mutableStateOf(false) }
                var deletingCompletedTasksDialog by remember { mutableStateOf(false) }
                var selectedHwForEdit: Task? by remember { mutableStateOf(null) }

                Scaffold(
                    topBar = { ApplicationTopBar(
                        onDeleteCompletedTasks = {
                            if (hwViewModel.countTasks { isDone } > 0) {
                                deletingCompletedTasksDialog = true
                            } else {
                                coroutineScope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = "No completed tasks to delete"
                                    )
                                }
                            }
                        }
                    ) },
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = { AppFAB(
                        onDebugButtonClick = {
                            hwViewModel.add(
                                title = "Test homework",
                                subjectId = Random
                                    .nextInt(0, 6)
                                    .takeUnless { it == 0 }
                            )
                        },
                        onFABClick = { addingNewHomework = true }
                    ) },
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
                ) { innerPadding ->
                    MainPage(
                        modifier = Modifier.padding(innerPadding),
                        hwViewModel = hwViewModel,
                        onHomeworkItemLongClick = { selectedHwForEdit = it },
                        onDeleteHomework = { task ->
                            hwViewModel.delete(task.id)
                            coroutineScope.launch { snackbarHostState.showSnackbar(
                                message = "Deleted ${task.taskType.name.lowercase()} '${task.title}'"
                            ) }
                        }
                    )

                    val editedHw = selectedHwForEdit
                    if (addingNewHomework) {
                        AddOrEditHomeworkDialog(
                            onDismissRequest = { addingNewHomework = false },
                            onCompleteRequest = { title, subjectId, isDone, taskType, dueAt ->
                                hwViewModel.add(title, subjectId, isDone, taskType, dueAt)
                                addingNewHomework = false
                            }
                        )
                    } else if (editedHw != null) {
                        AddOrEditHomeworkDialog(
                            onDismissRequest = { selectedHwForEdit = null },
                            onCompleteRequest = { title, subjectId, isDone, taskType, dueAt ->
                                hwViewModel.edit(editedHw.copy(
                                    title = title,
                                    subjectId = subjectId,
                                    isDone = isDone,
                                    taskType = taskType,
                                    dueAt = dueAt
                                ))
                                selectedHwForEdit = null
                            },
                            initialHw = editedHw
                        )
                    }

                    if (deletingCompletedTasksDialog) {
                        DeleteCompletedTasksDialog(
                            onDismissRequest = { deletingCompletedTasksDialog = false },
                            onCompleteRequest = {
                                hwViewModel.deleteCompleted()
                                deletingCompletedTasksDialog = false
                            }
                        )
                    }
                }
            }
        }
    }
}
