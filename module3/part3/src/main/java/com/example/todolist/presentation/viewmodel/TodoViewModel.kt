package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class TodoUiState(
    val todos: List<TodoItem> = emptyList(),
    val loading: Boolean = true,
    val error: String? = null
)

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase
) : ViewModel() {
    private val mutableState = MutableStateFlow(TodoUiState())
    val state = mutableState.asStateFlow()
    private val operations = Mutex()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            operations.withLock {
                mutableState.value = mutableState.value.copy(loading = true, error = null)
                update()
            }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            operations.withLock {
                try {
                    toggleTodo(id)
                    update()
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    mutableState.value = mutableState.value.copy(loading = false, error = "Не удалось изменить задачу")
                }
            }
        }
    }

    private suspend fun update() {
        try {
            mutableState.value = TodoUiState(todos = getTodos(), loading = false)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            mutableState.value = mutableState.value.copy(loading = false, error = "Не удалось загрузить задачи")
        }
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
