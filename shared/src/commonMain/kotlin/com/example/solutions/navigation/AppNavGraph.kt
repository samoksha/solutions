package com.example.solutions.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.example.solutions.core.navigation.route.AuthRoute
import com.example.solutions.core.navigation.route.HomeRoute
import com.example.solutions.feature.auth.presentation.screen.AuthScreen
import com.example.solutions.feature.home.presentation.screen.home.HomeScreen

fun EntryProviderScope<NavKey>.buildNavGraph() {
    entry<HomeRoute> {
        HomeScreen()
    }

    entry<AuthRoute> {
        AuthScreen()
    }
}