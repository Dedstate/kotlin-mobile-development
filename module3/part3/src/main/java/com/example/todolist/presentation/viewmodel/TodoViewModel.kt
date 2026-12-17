package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val mutableState = MutableStateFlow(TodoUiState())
    val state = mutableState.asStateFlow()

    fun onAction(action: TodoAction) {
        TODO("Handle UI actions using the use cases and update the state")
    }

    class Factory(
        private val getTodos: GetTodosUseCase,
        private val toggleTodo: ToggleTodoUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass == TodoViewModel::class.java)
            return TodoViewModel(getTodos, toggleTodo) as T
        }
    }
}
