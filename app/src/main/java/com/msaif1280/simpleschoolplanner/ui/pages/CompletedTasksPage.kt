package com.msaif1280.simpleschoolplanner.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.msaif1280.simpleschoolplanner.ui.components.HomeworkItem
import com.msaif1280.simpleschoolplanner.ui.dialogs.DeleteCompletedTasksDialog
import com.msaif1280.simpleschoolplanner.util.isPastToday
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel

@Composable
fun CompletedTasksPage(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    hwViewModel: HomeworkViewModel = viewModel()
) {
    BackHandler(onBack = onNavigateBack)

    val homeworks by hwViewModel.doneTasks.collectAsState()
    var deletingCompletedTasksDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Completed Tasks",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold
        )

        if (hwViewModel.countTasks { (taskType == TaskType.Exam && isPastToday()) || isDone } < 1) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Nothing to show",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Button(
                modifier = Modifier
                    .height(48.dp)
                    .fillMaxWidth(),
                onClick = { deletingCompletedTasksDialog = true },
                shape = MaterialTheme.shapes.small,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer
                )
            ) { Text("Delete completed tasks") }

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
