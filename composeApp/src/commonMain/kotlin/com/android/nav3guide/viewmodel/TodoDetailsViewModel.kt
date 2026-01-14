package com.android.nav3guide.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoDetailsViewModel(
    private val todo: String
): ViewModel() {

    private val _state= MutableStateFlow(TodoDetailsState(todo))

    val state= _state.asStateFlow()

    init {
        println("TodoDetailViewModel initialized for $todo")
    }

    override fun onCleared() {
        super.onCleared()
        println("TodoDetailViewModel cleared for $todo")
    }

}

data class TodoDetailsState(
    val todo: String
)