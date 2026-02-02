package com.example.myapplication

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoApp() {
    var taskText by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<TodoItem>()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📝 To-Do List") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                TextField(
                    value = taskText,
                    onValueChange = { taskText = it },
                    placeholder = { Text("Nhập công việc...") },
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    if (taskText.isNotBlank()) {
                        tasks = tasks + TodoItem(taskText)
                        taskText = ""
                    }
                }) {
                    Text("Add")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn {
                items(tasks) { task ->
                    TodoRow(task) {
                        tasks = tasks.map {
                            if (it == task) it.copy(done = !it.done) else it
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TodoRow(item: TodoItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Text(
            text = item.title,
            modifier = Modifier.padding(16.dp),
            style = TextStyle(
                textDecoration = if (item.done)
                    TextDecoration.LineThrough
                else TextDecoration.None
            )
        )
    }
}

data class TodoItem(
    val title: String,
    val done: Boolean = false
)
