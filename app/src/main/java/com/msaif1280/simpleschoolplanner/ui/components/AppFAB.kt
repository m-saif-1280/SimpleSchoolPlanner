package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.msaif1280.simpleschoolplanner.BuildConfig
import kotlin.random.Random

@Composable
fun AppFAB(
    onDebugButtonClick: () -> Unit,
    onFABClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (BuildConfig.DEBUG) {
            SmallFloatingActionButton(
                onClick = onDebugButtonClick,
                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Icon(
                    imageVector = Icons.Filled.Build,
                    contentDescription = "Add a test item"
                )
            }
        }

        FloatingActionButton(onClick = onFABClick) {
            Icon(
                imageVector = Icons.Filled.Add,
                contentDescription = "Add New Task"
            )
        }
    }
}