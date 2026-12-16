package com.example.solutions.core

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
