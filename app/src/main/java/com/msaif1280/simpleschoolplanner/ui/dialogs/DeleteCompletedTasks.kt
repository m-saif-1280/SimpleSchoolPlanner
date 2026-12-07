package com.msaif1280.simpleschoolplanner.ui.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.msaif1280.simpleschoolplanner.ui.components.DialogHeader

@Composable
fun DeleteCompletedTasksDialog(
    onDismissRequest: () -> Unit,
    onCompleteRequest: () -> Unit,
) {
    Dialog(onDismissRequest) {
        Surface(shape = MaterialTheme.shapes.extraLarge) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                DialogHeader(
                    title = "Delete Completed Tasks",
                    iconImageVector = Icons.Default.Delete,
                    desc = "Delete tasks",
                    iconTint = MaterialTheme.colorScheme.error
                )

                Text(
                    text = "Are you sure you want to delete all completed tasks?",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                Button(
                    modifier = Modifier.height(48.dp).fillMaxWidth(),
                    onClick = onCompleteRequest,
                    shape = MaterialTheme.shapes.small,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer,
                        contentColor = MaterialTheme.colorScheme.onErrorContainer
                    )
                ) { Text("Yes") }

                TextButton (
                    modifier = Modifier.height(48.dp).fillMaxWidth(),
                    onClick = onDismissRequest,
                    shape = MaterialTheme.shapes.small
                ) { Text("Cancel") }
            }
        }
    }
}