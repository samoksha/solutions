package com.example.solutions.core.toast

import android.content.Context
import android.widget.Toast

class ToastManagerImplAndroid(
    private val context: Context
) : ToastManager {

    override fun showToast(
        message: String,
        duration: Int ,
    ) {
        Toast.makeText(context, message, duration).show()
    }
}
