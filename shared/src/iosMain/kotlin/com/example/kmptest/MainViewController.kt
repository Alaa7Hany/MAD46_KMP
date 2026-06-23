package com.example.kmptest

import androidx.compose.ui.window.ComposeUIViewController
import com.example.kmptest.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initKoin() }
) { App() }