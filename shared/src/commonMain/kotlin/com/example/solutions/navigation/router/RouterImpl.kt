package com.example.solutions.navigation.router

import androidx.navigation3.runtime.NavKey
import com.example.solutions.core.navigation.router.NavigationAction
import com.example.solutions.core.navigation.router.Router
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlin.concurrent.atomics.AtomicLong
import kotlin.concurrent.atomics.AtomicReference
import kotlin.concurrent.atomics.ExperimentalAtomicApi
import kotlin.time.TimeSource

/**
 *
 * Avoid passing `backStack` directly into [RouterImpl]:
 * - **Thread safety & buffering:** Can be safely called from `Dispatchers.IO` or during configuration changes—`backStack.action()` will still execute on `Dispatchers.Main.immediate`.
 * - **Surviving UI recreation (screen rotation, theme changes):** Because `Channel(Channel.BUFFERED)` is buffered, if a background request finishes and calls `router.navigate(...)` right as the old `Activity` is destroyed and the new one hasn't rendered `AppNavDisplay` yet, the command won't be lost; it will wait in the queue and execute as soon as `LaunchedEffect` restarts.
 * - **Atomicity:** Operations such as `clear(); add(route)` execute in a single pass over `backStack` without intermediate recompositions.
 * - **Testability:** You can easily pass `debouncePeriod = 0L` (or `throttleDurationMs = 0L`) in `ViewModel` unit tests so tests don't have to wait 500 ms between navigation assertions.
 */
@OptIn(ExperimentalAtomicApi::class)
class RouterImpl(
    private val exitHandler: AppExitHandler,
    private val debouncePeriod: Long = 500L
) : Router {
    private val startMark = TimeSource.Monotonic.markNow()
    private val lastActionMillis = AtomicLong(-debouncePeriod)

    private val _actions = Channel<NavigationAction>(Channel.BUFFERED)
    override fun observe(): Flow<NavigationAction> = _actions.receiveAsFlow()

    override fun goBack() = sendThrottled {
        if (size > 1) removeLastOrNull()
        else exitHandler.exitApp()
    }

    override fun navigate(route: NavKey) {
        sendThrottled { add(route) }
    }

    override fun replace(route: NavKey) {
        sendThrottled {
            removeLastOrNull()
            add(route)
        }
    }

    override fun newRoot(route: NavKey) {
        sendThrottled {
            clear()
            add(route)
        }
    }

    override fun newChain(vararg routes: NavKey) {
        if (routes.isNotEmpty()) {
            sendThrottled { addAll(routes) }
        }
    }

    override fun newRootChain(vararg routes: NavKey) {
        if (routes.isNotEmpty()) {
            sendThrottled {
                clear()
                addAll(routes)
            }
        }
    }

    /**
     * Atomically updates the timestamp via [AtomicReference.compareAndSet].
     * If multiple threads invoke navigation concurrently, only the first succeeds
     * while subsequent calls are discarded without thread blocking.
     */
    private fun sendThrottled(action: NavigationAction) {
        val nowMillis = startMark.elapsedNow().inWholeMilliseconds
        val lastMillis = lastActionMillis.load()

        if (nowMillis - lastMillis < debouncePeriod) {
            return
        }

        if (lastActionMillis.compareAndSet(lastMillis, nowMillis)) {
            _actions.trySend(action)
        }
    }
}
