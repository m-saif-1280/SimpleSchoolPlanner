package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.ui.theme.SimpleSchoolPlannerTheme
import com.msaif1280.simpleschoolplanner.BuildConfig
import com.msaif1280.simpleschoolplanner.data.Subject
import com.msaif1280.simpleschoolplanner.data.TaskType
import com.msaif1280.simpleschoolplanner.util.toDisplayDate

@Composable
fun HomeworkItem(
    homework: Task,
    onSingleClick: (Boolean) -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val completable = homework.taskType != TaskType.Exam
    val strikethrough = if (completable && homework.isDone) TextDecoration.LineThrough else null
    val textColor = if (completable && homework.isDone) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    val hwSubject = Subject.find(homework.subjectId)

    Surface(color = MaterialTheme.colorScheme.surfaceContainer, shape = MaterialTheme.shapes.medium) {
        Column(
            modifier = modifier
                .combinedClickable(
                    onClick = { if (completable) onSingleClick(!homework.isDone) },
                    onLongClick = onLongClick,
                    role = Role.Checkbox
                )
                .padding(12.dp),
        ) {
            Row {
                if (completable)
                    Checkbox(checked = homework.isDone, onCheckedChange = null, modifier = Modifier.padding(top = 4.dp))
                else
                    Icon(Icons.Filled.DateRange, contentDescription = "Exam icon")

                Spacer(Modifier.width(12.dp))
                Text(homework.title, textDecoration = strikethrough, color = textColor)
            }
            Column(Modifier.padding(start = 36.dp)) {
                if (BuildConfig.DEBUG) { Text("Debug: id=${homework.id}", style = MaterialTheme.typography.bodySmall) }
                if (homework.dueAt != null) {
                    Text("Due at: ${homework.dueAt.toDisplayDate()}", style = MaterialTheme.typography.bodySmall)
                }
                if (hwSubject != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = hwSubject.name,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.width(4.dp))
                        Box(Modifier
                            .size(12.dp)
                            .background(hwSubject.color, CircleShape))
                    }
                }
            }
        }
    }
}

@Preview(name = "Homework Item Preview")
@Composable
fun PreviewHomeworkItem() {
    SimpleSchoolPlannerTheme {
        Surface {
            Column {
                for (i in 1..10) {
                    val subjectId = if (i % 5 == 0) null else i % 5
                    HomeworkItem(
                        Task(id = i, title = "Homework #$i", subjectId, isDone = i % 2 == 0),
                        onSingleClick = {}, onLongClick = {}
                    )
                }
            }
        }
    }
}