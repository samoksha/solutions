package com.example.solutions.feature.auth.presentation.screen.viewmodel

import com.example.solutions.core.mvi.MviViewModel
import com.example.solutions.core.navigation.route.HomeRoute
import com.example.solutions.core.navigation.router.Router

class AuthViewModel(
    private val router: Router,
) : MviViewModel<AuthState, AuthIntent, AuthEffect>() {

    override val initialState: AuthState = AuthState()

    override fun handleIntent(intent: AuthIntent) = when (intent) {
        AuthIntent.NavigateBack -> router.goBack()
        AuthIntent.Authenticate -> router.navigate(HomeRoute)
    }
}
