package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Checkbox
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
import com.msaif1280.simpleschoolplanner.data.Homework
import com.msaif1280.simpleschoolplanner.ui.theme.SimpleSchoolPlannerTheme
import com.msaif1280.simpleschoolplanner.BuildConfig
import com.msaif1280.simpleschoolplanner.data.Subject

@Composable
fun HomeworkItem(
    homework: Homework,
    onSingleClick: (Boolean) -> Unit,
    onLongClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strikethrough = if (homework.isDone) TextDecoration.LineThrough else null
    val textColor = if (homework.isDone) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    val hwSubject = Subject.find(homework.subjectId)

    Surface(color = MaterialTheme.colorScheme.surfaceContainer, shape = MaterialTheme.shapes.medium) {
        Row(
            modifier = modifier
                .combinedClickable(
                    onClick = { onSingleClick(!homework.isDone) },
                    onLongClick = onLongClick,
                    role = Role.Checkbox
                )
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Checkbox(checked = homework.isDone, onCheckedChange = null)
            Spacer(Modifier.width(16.dp))
            Column {
                Text(homework.title, textDecoration = strikethrough, color = textColor)
                if (hwSubject != null) {
                    Text(
                        "Subject: ${hwSubject.name}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                if (BuildConfig.DEBUG) { Text("Debug: id=${homework.id}", style = MaterialTheme.typography.bodySmall) }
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
                        Homework(id = i, title = "Homework #$i", subjectId, isDone = i % 2 == 0),
                        onSingleClick = {}, onLongClick = {}
                    )
                }
            }
        }
    }
}