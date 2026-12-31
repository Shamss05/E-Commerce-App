package com.example.assignment_3.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel<S, A, UIE> : ViewModel() {

    abstract fun createState(): S

    protected val state: MutableStateFlow<S> = MutableStateFlow(createState())
    val stateFlow = state.asStateFlow()

    abstract fun doAction(action: A)

    private val _events = MutableSharedFlow<UIE>()
    val uiEvents = _events.asSharedFlow()

    protected fun emitEvent(event: UIE) {
        viewModelScope.launch {
            _events.emit(event)
        }
    }
}
