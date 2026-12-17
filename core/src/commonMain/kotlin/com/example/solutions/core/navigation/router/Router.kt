package com.example.solutions.core.navigation.router

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import kotlinx.coroutines.flow.Flow

typealias NavigationAction = NavBackStack<NavKey>.() -> Unit

interface Router {

    fun observe(): Flow<NavigationAction>

    fun goBack()

    fun navigate(route: NavKey)

    fun replace(route: NavKey)

    fun newRoot(route: NavKey)

    fun newChain(vararg routes: NavKey)

    fun newRootChain(vararg routes: NavKey)
}
