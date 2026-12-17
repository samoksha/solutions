package com.example.solutions.core.toast

interface ToastManager {

    fun showToast(
        message: String,
        duration: Int = 0,
    )
}
