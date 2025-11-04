package com.example.quotegenerator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    QuoteScreen()
                }
            }
        }
    }
}

@Composable
fun QuoteScreen() {
    val quotes = listOf(
        "Stay ready so you don’t have to get ready.",
        "Discipline beats motivation.",
        "Small steps daily become big results.",
        "Consistency compounds.",
        "You only lose if you quit."
    )

    var index by remember { mutableStateOf(Random.nextInt(quotes.size)) }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Motivation", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(12.dp))
        Text(quotes[index], style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(24.dp))
        Button(onClick = { index = Random.nextInt(quotes.size) }) { Text("New Quote") }
    }
}
