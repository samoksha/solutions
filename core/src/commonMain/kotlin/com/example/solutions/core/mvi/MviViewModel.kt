package com.example.solutions.core.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Base MVI [ViewModel] that manages UI state and handles screen business logic across configuration changes.
 *
 * Follows a unidirectional data flow:
 * - Exposes persistent UI state via [state] ([S]).
 * - Receives user actions via [handleIntent] ([I]).
 * - Emits one-off side effects via [effect] ([E]).
 *
 * Must not hold references to UI components, Composables, or lifecycle owners.
 */
abstract class MviViewModel<S : MviState, I : MviIntent, E : MviEffect> : ViewModel() {

    /**
     * The initial instance of state that is used at [MviViewModel] initialization.
     */
    abstract val initialState: S

    /**
     * A read-only [StateFlow] emitting the persistent UI state.
     * The UI layer should collect this to render the screen elements.
     */
    private val _state: MutableStateFlow<S> by lazy { MutableStateFlow(initialState) }
    val state: StateFlow<S> by lazy { _state.asStateFlow() }

    /**
     * A hot [kotlinx.coroutines.flow.Flow] emitting single-use side effects.
     * Uses a buffered channel underneath to guarantee delivery even during configuration changes.
     *
     * Send here one-off events
     * - `ShowToast(val message: String)`
     * - `ShowSnackbar(val message: String, val actionLabel: String?)`
     * - `ShowErrorDialog(val exception: Throwable)`
     * - `OpenDetails(val itemId: String)`
     * - `CloseKeyboard`
     * - `TriggerVibration`
     * - `RequestPermissions(val permissions: List<String>)`
     */
    private val _effect: Channel<E> = Channel(Channel.BUFFERED)
    val effect: ReceiveChannel<E> by lazy { _effect }

    /**
     * Property that returns current instance of [state].
     */
    protected val currentState: S
        get() = state.value

    /**
     * Updates the [state] atomically using the specified [mutation] of its value.
     * [mutation] may be evaluated multiple times, if value is being concurrently updated.
     *
     * @param mutation the mapping function to be applied to update the [state].
     */
    protected fun updateState(mutation: (S) -> S) = _state.update { mutation(it) }

    /**
     * Callback function that supposed to receive an [intent] from UI layer.
     *
     * Should be overridden and implemented in
     */
    abstract fun handleIntent(intent: I)

    /**
     * Dispatches a single-use side effect to the UI layer asynchronously.
     * Accessible only within subclasses.
     *
     * @param effect the event to be delivered to the UI layer (e.g., navigation or snackbar).
     */
    protected fun emitEffect(effect: E) {
        viewModelScope.launch(effectDispatcher) {
            _effect.send(effect)
        }
    }

    /**
     * Defines [CoroutineDispatcher] that will be used for effect emitter coroutine context.
     */
    protected open val effectDispatcher: CoroutineDispatcher = Dispatchers.Main.immediate
}
