package com.example.solutions.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.example.solutions.core.navigation.route.AuthRoute
import com.example.solutions.core.navigation.route.HomeRoute
import com.example.solutions.core.navigation.router.Router
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import org.koin.compose.koinInject

val config = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(AuthRoute::class, AuthRoute.serializer())
            subclass(HomeRoute::class, HomeRoute.serializer())
        }
    }
}

/**
 * [NavDisplay] (Navigation 3) replaces `NavHost` (Navigation 2).
 */
@Composable
fun AppNavDisplay() {
    val router: Router = koinInject()
    val backStack = rememberNavBackStack(config, AuthRoute)

    LaunchedEffect(router, backStack) {
        withContext(Dispatchers.Main.immediate) {
            router.observe().collect { action ->
                backStack.action()
            }
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = { router.goBack() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(), // save state on process recreation
            rememberViewModelStoreNavEntryDecorator(),      // bind the ViewModel to the screen lifecycle
        ),
        entryProvider = entryProvider { buildNavGraph() },
    )
}
