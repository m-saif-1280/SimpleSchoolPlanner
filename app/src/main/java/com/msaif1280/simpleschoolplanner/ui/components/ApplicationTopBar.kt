package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

/**
 * Top app bar for the application
 * @param onDeleteCompletedTasks Called when the user requests to delete completed tasks
 */
@Composable
fun ApplicationTopBar(
    onDeleteCompletedTasks: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    TopAppBar(
        title = { Text("Simple School Planner") },
        actions = {
            IconButton(onClick = { menuExpanded = true }) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "More options"
                )
            }

            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Delete Completed Tasks") },
                    leadingIcon = { Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null
                    ) },
                    onClick = { onDeleteCompletedTasks(); menuExpanded = false }
                )
            }
        }
    )
}