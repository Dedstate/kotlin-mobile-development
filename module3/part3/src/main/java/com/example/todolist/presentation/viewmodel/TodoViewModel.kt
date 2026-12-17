package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todolist.domain.usecase.ObserveTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoViewModel(
    private val observeTodos: ObserveTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    // TODO: Derive UI state from observeTodos() when the repository is implemented.
    private val mutableState = MutableStateFlow(TodoUiState())
    val state = mutableState.asStateFlow()

    fun onAction(action: TodoAction) {
        TODO("Handle UI actions using the use cases and update the state")
    }

    class Factory(
        private val observeTodos: ObserveTodosUseCase,
        private val toggleTodo: ToggleTodoUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass == TodoViewModel::class.java)
            return TodoViewModel(observeTodos, toggleTodo) as T
        }
    }
}
