package com.example.solutions.feature.home.presentation.screen.home.viewmodel

import com.example.solutions.core.mvi.MviEffect

sealed interface HomeEffect : MviEffect {

    data class ShowToast(val message: String) : HomeEffect
}
