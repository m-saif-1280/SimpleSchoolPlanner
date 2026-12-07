package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

/**
 * Top app bar for the application
 */
@Composable
fun ApplicationTopBar() {
    TopAppBar(
        title = { Text("Simple School Planner") }
    )
}