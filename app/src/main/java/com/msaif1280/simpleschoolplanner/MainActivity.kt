package com.msaif1280.simpleschoolplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.msaif1280.simpleschoolplanner.data.Homework
import com.msaif1280.simpleschoolplanner.ui.components.HomeworkItem
import com.msaif1280.simpleschoolplanner.ui.dialogs.AddHomeworkDialog
import com.msaif1280.simpleschoolplanner.ui.theme.SimpleSchoolPlannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleSchoolPlannerTheme {
                val homeworks = remember { mutableStateListOf<Homework>().apply {
                    for (i in 1..5) { add(Homework(id = i, title = "Homework #$i", subject = "cs")) }
                } }
                var nextId by remember { mutableIntStateOf(5) }
                var addingNewHomework by remember { mutableStateOf(false) }

                Scaffold(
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
                    LazyColumn(
                        modifier = Modifier.padding(innerPadding),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(homeworks, key = { it.id }) { hw ->
                            HomeworkItem(
                                homework = hw,
                                onCheckedChange = { newIsDone ->
                                    val i = homeworks.indexOfFirst { it.id == hw.id }
                                    homeworks[i] = homeworks[i].copy(isDone = newIsDone)
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    if (addingNewHomework) {
                        AddHomeworkDialog(
                            onDismissRequest = {addingNewHomework = false},
                            onCompleteRequest = { title, subject, isDone ->
                                homeworks.add(Homework(id = ++nextId, title, subject, isDone))
                                addingNewHomework = false
                            }
                        )
                    }
                }
            }
        }
    }
}
