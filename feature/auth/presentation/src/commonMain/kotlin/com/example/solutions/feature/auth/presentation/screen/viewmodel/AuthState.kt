package com.example.solutions.feature.auth.presentation.screen.viewmodel

import com.example.solutions.core.mvi.MviState

data class AuthState(
    val isLoading: Boolean = false,
) : MviState