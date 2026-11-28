package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.msaif1280.simpleschoolplanner.data.Homework

@Composable
fun HomeworkItem(
    homework: Homework,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.toggleable(
            homework.isDone,
            onValueChange = onCheckedChange
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = homework.isDone, onCheckedChange = null)
        Column {
            Text(homework.title)
            Text("Subject: ${homework.subject}", style = MaterialTheme.typography.bodySmall)
            Text("Debug: id=${homework.id}", style = MaterialTheme.typography.bodySmall)
        }
    }
}