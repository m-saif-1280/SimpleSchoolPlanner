package com.msaif1280.simpleschoolplanner.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.msaif1280.simpleschoolplanner.data.Task
import com.msaif1280.simpleschoolplanner.data.TaskType
import com.msaif1280.simpleschoolplanner.ui.components.SubjectPicker
import com.msaif1280.simpleschoolplanner.util.toDisplayDate
import com.msaif1280.simpleschoolplanner.util.toEpochMillis
import com.msaif1280.simpleschoolplanner.util.toLocalDateUTC
@Composable
private fun AddHomeworkHeader() {
    Icon(
        imageVector = Icons.Filled.AddCircle,
        contentDescription = "Add homework icon"
    )

    Text(
        text = "Add homework",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
private fun EditHomeworkHeader(taskType: TaskType) {
    Icon(
        imageVector = Icons.Default.Edit,
        contentDescription = "Edit homework icon"
    )

    Text(
        text = "Edit ${taskType.toString().lowercase()}",
        style = MaterialTheme.typography.headlineMedium,
        fontWeight = FontWeight.SemiBold
    )
}

/**
 * Dialog for adding and editing homework
 *
 * @param onDismissRequest When dialog is dismissed or user clicks 'Cancel'
 * @param onCompleteRequest When 'Confirm' is clicked
 * @param initialHw Non-null value means editing old homework; null means creating new homework
 */
@Composable
fun AddOrEditHomeworkDialog(
    onDismissRequest: () -> Unit,
    onCompleteRequest: (String, Int?, Boolean, TaskType, Long?) -> Unit,
    initialHw: Task? = null
) {
    val titleInputState = remember { TextFieldState(initialHw?.title ?: "") }
    var isDoneInputState by remember { mutableStateOf(initialHw?.isDone ?: false) }
    var selectedSubjectId by remember { mutableStateOf(initialHw?.subjectId) }
    var selectedTaskType by remember { mutableStateOf(initialHw?.taskType ?: TaskType.Homework) }
    var selectedDueDate by remember { mutableStateOf<Long?>(null) }
    val confirmButtonEnabled = titleInputState.text.isNotBlank() && (selectedTaskType == TaskType.Reminder || selectedSubjectId != null)
    var isSelectDateDialogActive by remember { mutableStateOf(false) }

    Dialog(onDismissRequest) {
        Surface(
            shape = MaterialTheme.shapes.extraLarge
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (initialHw == null) AddHomeworkHeader() else EditHomeworkHeader(initialHw.taskType)

                OutlinedTextField(
                    state = titleInputState,
                    label = { Text("Title") },
                    lineLimits = TextFieldLineLimits.SingleLine
                )
                if (selectedTaskType != TaskType.Reminder) {
                    SubjectPicker(
                        selectedId = selectedSubjectId,
                        onSelected = { selectedSubjectId = it })
                }

                if (selectedTaskType != TaskType.Exam) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .toggleable(
                                value = isDoneInputState,
                                onValueChange = { isDoneInputState = it },
                                role = Role.Switch
                            )
                    ) {
                        Text("Is it already done?", modifier = Modifier.weight(1f))
                        Switch(checked = isDoneInputState, onCheckedChange = null)
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Due by:")
                    Spacer(Modifier.weight(1f))
                    SplitButtonLayout(
                        leadingButton = {
                            SplitButtonDefaults.LeadingButton(onClick = { isSelectDateDialogActive = true }) {
                                Text(selectedDueDate?.toDisplayDate() ?:  "Select date")
                        }},
                        trailingButton = {
                            SplitButtonDefaults.TrailingButton(onClick = { selectedDueDate = null }) {
                                Icon(imageVector = Icons.Default.Delete, contentDescription = "Clear due date")
                            }
                        }
                    )
                }

                Text("Task type: ")
                SingleChoiceSegmentedButtonRow {
                    TaskType.entries.forEachIndexed { index, type ->
                        SegmentedButton(
                            selected = selectedTaskType == type,
                            onClick = { selectedTaskType = type },
                            shape = SegmentedButtonDefaults.itemShape(index, TaskType.entries.size)
                        ) { Text(type.name) }
                    }
                }

                Button(
                    modifier = Modifier
                        .height(48.dp)
                        .fillMaxWidth(),
                    onClick = {
                        onCompleteRequest(
                            titleInputState.text.trim().toString(),
                            selectedSubjectId.takeUnless { selectedTaskType == TaskType.Reminder },
                            selectedTaskType != TaskType.Exam && isDoneInputState,
                            selectedTaskType,
                            selectedDueDate
                        )
                    },
                    enabled = confirmButtonEnabled,
                    shape = MaterialTheme.shapes.small
                ) { Text("Confirm") }

                TextButton (
                    modifier = Modifier
                        .height(48.dp)
                        .fillMaxWidth(),
                    onClick = onDismissRequest,
                    shape = MaterialTheme.shapes.small
                ) { Text("Cancel") }
            }

            if (isSelectDateDialogActive) {
                val datePickerState = rememberDatePickerState()

                DatePickerDialog(
                    onDismissRequest = { isSelectDateDialogActive = false },
                    confirmButton = {
                        Button(
                            onClick = {
                                selectedDueDate = datePickerState
                                    .selectedDateMillis
                                    ?.toLocalDateUTC()
                                    ?.toEpochMillis()
                                isSelectDateDialogActive = false
                            }
                        ) { Text("Confirm") }
                    },
                    dismissButton = { TextButton(onClick = {isSelectDateDialogActive = false}) { Text("Cancel")} }
                ) { DatePicker(state = datePickerState) }
            }
        }
    }
}