package com.example.solutions.feature.home.presentation.screen.home.viewmodel

import com.example.solutions.core.mvi.MviViewModel

class HomeViewModel() : MviViewModel<HomeState, HomeIntent, HomeEffect>() {

    override val initialState: HomeState = HomeState()

    override fun handleIntent(intent: HomeIntent) = when (intent) {
        HomeIntent.NavigateBack -> TODO()
    }
}
