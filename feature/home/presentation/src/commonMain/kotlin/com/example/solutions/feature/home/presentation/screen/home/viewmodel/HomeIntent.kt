package com.example.solutions.feature.home.presentation.screen.home.viewmodel

import com.example.solutions.core.mvi.MviIntent

sealed interface HomeIntent : MviIntent {

    object NavigateBack : HomeIntent
}
