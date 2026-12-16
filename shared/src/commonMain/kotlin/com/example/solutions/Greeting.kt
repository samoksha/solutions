package com.example.solutions

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return sayHello(platform.name)
    }
}

fun sayHello(to: String): String =
    "Hello, $to!"