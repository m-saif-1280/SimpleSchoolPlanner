package com.msaif1280.simpleschoolplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.msaif1280.simpleschoolplanner.data.Homework
import com.msaif1280.simpleschoolplanner.ui.dialogs.AddOrEditHomeworkDialog
import com.msaif1280.simpleschoolplanner.ui.pages.MainPage
import com.msaif1280.simpleschoolplanner.ui.theme.SimpleSchoolPlannerTheme
import com.msaif1280.simpleschoolplanner.viewmodels.HomeworkViewModel
import kotlin.getValue

class MainActivity : ComponentActivity() {
    private val hwViewModel: HomeworkViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleSchoolPlannerTheme {
                var addingNewHomework by remember { mutableStateOf(false) }
                var selectedHwForEdit: Homework? by remember { mutableStateOf(null) }

                Scaffold(
                    topBar = { TopAppBar(
                        title = { Text("Simple School Planner") }
                    ) },
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        FloatingActionButton(onClick = {addingNewHomework = true}) {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = "Add New Task"
                            )
                        }
                    }
                ) { innerPadding ->
                    MainPage(
                        modifier = Modifier.padding(innerPadding),
                        hwViewModel = hwViewModel,
                        onHomeworkItemLongClick = { selectedHwForEdit = it }
                    )

                    val editedHw = selectedHwForEdit
                    if (addingNewHomework) {
                        AddOrEditHomeworkDialog(
                            onDismissRequest = { addingNewHomework = false },
                            onCompleteRequest = { title, subject, isDone ->
                                hwViewModel.add(title, subject, isDone)
                                addingNewHomework = false
                            }
                        )
                    } else if (editedHw != null) {
                        AddOrEditHomeworkDialog(
                            onDismissRequest = { selectedHwForEdit = null },
                            onCompleteRequest = { title, subject, isDone ->
                                hwViewModel.edit(editedHw.copy(
                                    title = title, subject = subject, isDone = isDone
                                ))
                                selectedHwForEdit = null
                            },
                            initialHw = editedHw
                        )
                    }
                }
            }
        }
    }
}
