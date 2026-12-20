package com.msaif1280.simpleschoolplanner.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msaif1280.simpleschoolplanner.data.TaskType
import com.msaif1280.simpleschoolplanner.ui.components.AppFAB
import com.msaif1280.simpleschoolplanner.ui.components.HomeworkItem
import com.msaif1280.simpleschoolplanner.ui.dialogs.DeleteCompletedTasksDialog
import com.msaif1280.simpleschoolplanner.util.isPastToday
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel
import kotlin.random.Random

@Composable
fun CompletedTasksPage(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    hwViewModel: HomeworkViewModel = viewModel()
) {
    BackHandler(onBack = onNavigateBack)

    val homeworks by hwViewModel.doneTasks.collectAsState()
    val isNoOfCompletedTasksZero by remember { derivedStateOf {
        hwViewModel.countTasks { (taskType == TaskType.Exam && isPastToday()) || isDone } < 1
    } }
    var deletingCompletedTasksDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(
            title = { Text("Completed tasks") },
            navigationIcon = {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        ) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { deletingCompletedTasksDialog = true },
                containerColor = MaterialTheme.colorScheme.errorContainer
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Completed Tasks"
                )
            }
        },
    ) { innerPadding ->
        val totalPadding = innerPadding + PaddingValues(horizontal = 16.dp)

        Box(modifier = Modifier.padding(paddingValues = totalPadding)) {
            if (isNoOfCompletedTasksZero) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Nothing to show",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(homeworks, key = { it.id }) { hw ->
                        HomeworkItem(
                            homework = hw,
                            onSingleClick = { hwViewModel.edit(hw.copy(isDone = it)) },
                            onLongClick = {},
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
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
