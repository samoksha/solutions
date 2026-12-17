package com.example.solutions

import androidx.compose.ui.window.ComposeUIViewController
import com.example.solutions.di.initKoin
import com.example.solutions.logger.initNapierLogger

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
        initNapierLogger()
    }
) { App() }
