package com.example.solutions.feature.auth.presentation.screen.viewmodel

import com.example.solutions.core.mvi.MviEffect

sealed interface AuthEffect : MviEffect {

    data class ShowToast(val message: String) : AuthEffect
}
