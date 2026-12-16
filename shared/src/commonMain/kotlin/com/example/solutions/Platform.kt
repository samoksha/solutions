package com.example.solutions

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
