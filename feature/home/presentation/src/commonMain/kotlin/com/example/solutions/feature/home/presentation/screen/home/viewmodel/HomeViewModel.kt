package com.example.solutions.feature.home.presentation.screen.home.viewmodel

import com.example.solutions.core.cost.LOGGER_TAG
import com.example.solutions.core.mvi.MviViewModel
import io.github.aakira.napier.Napier

class HomeViewModel() : MviViewModel<HomeState, HomeIntent, HomeEffect>() {

    override val initialState: HomeState = HomeState()

    init {
        Napier.d(tag = LOGGER_TAG) { "HomeViewModel | init()" }
    }

    override fun handleIntent(intent: HomeIntent) = when (intent) {
        HomeIntent.NavigateBack -> TODO()
    }
}
