package com.example.simpletodolist


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.GenericFontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.Delete

@Composable
fun TodoScreen() {
    var taskToDelete by remember { mutableStateOf<Task?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    val Monospace: GenericFontFamily
    val tasks = remember { mutableStateListOf<Task>() }
    var showDialog by remember { mutableStateOf(false) }
    var taskText by remember { mutableStateOf("") }
    var editingTask by remember { mutableStateOf<Task?>(null) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingTask = null
                    taskText = ""
                    showDialog = true
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Task")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF8CA86), RoundedCornerShape(12.dp))
                    .padding(20.dp)
            ) {
                Text(
                    text = "Add Tasks here",
                    style = MaterialTheme.typography.headlineLarge,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2B1B0F)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            LazyColumn {

                items(
                    items = tasks,
                    key = { it.id }
                ) { task ->

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFBE2B8)
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                editingTask = task
                                taskText = task.title
                                showDialog = true
                            }
                    ) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Text(
                                text = task.title,
                                modifier = Modifier.weight(2f),
                                fontFamily = FontFamily.SansSerif,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2B1B0F)
                            )

                            IconButton(
                                onClick = {
                                    taskToDelete = task
                                    showDeleteDialog = true
                                }
                            ) {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = "Delete Task"
                                )
                            }

                        }

                    }

                }

            }

        }

        if (showDialog) {

            AlertDialog(

                onDismissRequest = { showDialog = false },

                confirmButton = {

                    TextButton(
                        onClick = {

                            if (editingTask == null) {

                                tasks.add(Task(tasks.size + 1, taskText))

                            } else {
                                val index = tasks.indexOf(editingTask)

                                if (index != -1){
                                    tasks[index] = Task(editingTask!!.id, taskText)
                                }


                            }

                            taskText = ""
                            editingTask = null
                            showDialog = false
                        }
                    ) {
                        Text("Save")
                    }

                },

                dismissButton = {

                    TextButton(
                        onClick = { showDialog = false }
                    ) {
                        Text("Cancel")
                    }

                },

                title = { Text("Task") },

                text = {

                    OutlinedTextField(
                        value = taskText,
                        onValueChange = { taskText = it },
                        label = { Text("Task Name") }
                    )

                }

            )
        }

        if (showDeleteDialog) {

            AlertDialog(

                onDismissRequest = { showDeleteDialog = false },

                confirmButton = {

                    TextButton(onClick = {

                        tasks.remove(taskToDelete)

                        showDeleteDialog = false
                        taskToDelete = null

                    }) {
                        Text("Delete")
                    }

                },

                dismissButton = {

                    TextButton(onClick = {

                        showDeleteDialog = false
                        taskToDelete = null

                    }) {
                        Text("Cancel")
                    }

                },

                title = { Text("Delete Task") },

                text = { Text("Are you sure you want to delete this task?") }

            )
        }
    }
}