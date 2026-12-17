package com.example.solutions.feature.home.presentation.screen.home.viewmodel

import com.example.solutions.core.mvi.MviState

data class HomeState(
    val isLoading: Boolean = false,
) : MviState