package com.example.solutions

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.solutions.navigation.AppNavDisplay

@Composable
@Preview
fun App() {
    MaterialTheme {
        AppNavDisplay()
    }
}
