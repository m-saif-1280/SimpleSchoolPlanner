package com.msaif1280.simpleschoolplanner.ui.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.msaif1280.simpleschoolplanner.data.Homework
import com.msaif1280.simpleschoolplanner.ui.components.HomeworkItem
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel

@Composable
fun MainPage(
    modifier: Modifier = Modifier,
    onHomeworkItemLongClick: (Homework) -> Unit,
    hwViewModel: HomeworkViewModel = viewModel(),
) {
    val homeworks by hwViewModel.homework.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(items = homeworks, key = { it.id }) { hw ->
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