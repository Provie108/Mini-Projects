package com.example.tasktracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    TaskTrackerScreen()
                }
            }
        }
    }
}

@Composable
fun TaskTrackerScreen() {
    var text by remember { mutableStateOf(TextFieldValue("")) }
    var tasks by remember { mutableStateOf(listOf<String>()) }

    Column(Modifier.padding(16.dp)) {
        Text("Task Tracker", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                label = { Text("New task") },
                modifier = Modifier.weight(1f)
            )
            Button(onClick = {
                val t = text.text.trim()
                if (t.isNotEmpty()) {
                    tasks = tasks + t
                    text = TextFieldValue("")
                }
            }) { Text("Add") }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tasks) { task ->
                Card(Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(task)
                        TextButton(onClick = { tasks = tasks - task }) { Text("Delete") }
                    }
                }
            }
        }
    }
}
