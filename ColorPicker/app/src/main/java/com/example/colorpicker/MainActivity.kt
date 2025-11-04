package com.example.colorpicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    ColorPickerScreen()
                }
            }
        }
    }
}

@Composable
fun ColorPickerScreen() {
    var r by remember { mutableStateOf(128f) }
    var g by remember { mutableStateOf(128f) }
    var b by remember { mutableStateOf(128f) }

    val color = Color(r / 255f, g / 255f, b / 255f)

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Color Picker", style = MaterialTheme.typography.headlineMedium)

        Box(Modifier.fillMaxWidth().height(140.dp).background(color))

        SliderWithLabel("R", r) { r = it }
        SliderWithLabel("G", g) { g = it }
        SliderWithLabel("B", b) { b = it }
    }
}

@Composable
fun SliderWithLabel(label: String, value: Float, onChange: (Float) -> Unit) {
    Column(Modifier.fillMaxWidth()) {
        Text("$label: ${value.toInt()}")
        Slider(value = value, onValueChange = onChange, valueRange = 0f..255f)
    }
}
