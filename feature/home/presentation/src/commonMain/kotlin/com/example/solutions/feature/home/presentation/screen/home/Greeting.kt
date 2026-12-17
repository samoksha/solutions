package com.example.solutions.feature.home.presentation.screen.home

import com.example.solutions.core.getPlatform

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}

fun sayHello(to: String): String =
    "Hello, $to!"