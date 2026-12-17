package com.example.solutions.feature.auth.presentation.screen.viewmodel

import com.example.solutions.core.mvi.MviIntent

sealed interface AuthIntent : MviIntent {

    object NavigateBack : AuthIntent
    object Authenticate : AuthIntent
}
