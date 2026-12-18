package com.msaif1280.simpleschoolplanner.ui.pages

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msaif1280.simpleschoolplanner.ui.components.HomeworkItem
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel

@Composable
fun CompletedTasksPage(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    hwViewModel: HomeworkViewModel = viewModel()
) {
    BackHandler(onBack = onNavigateBack)
    val homeworks by hwViewModel.doneTasks.collectAsState()

    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text(
            text = "Completed Tasks",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(Modifier.size(16.dp))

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
