package com.msaif1280.simpleschoolplanner.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.TextLayoutInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.msaif1280.simpleschoolplanner.data.Homework

@Composable
fun AddHomeworkDialog(
    onDismissRequest: () -> Unit,
    onCompleteRequest: (Homework) -> Unit
) {
    var titleInputState = remember { TextFieldState() }
    var subjInputState = remember { TextFieldState() }
    Dialog(onDismissRequest) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = Icons.Filled.AddCircle,
                contentDescription = "Add homework icon"
            )

            Text(
                text = "Add homework",
                style = MaterialTheme.typography.displayLarge,
            )

            OutlinedTextField(
                state = titleInputState,
                supportingText = { Text("Title") }
            )
            OutlinedTextField(
                state = subjInputState,
                supportingText = { Text("Subject") }
            )
        }
    }
}