package com.example.kmptest

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.kmptest.presentation.view.ArticlesScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        ArticlesScreen()
    }
}