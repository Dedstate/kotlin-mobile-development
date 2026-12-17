package com.example.todolist.presentation.viewmodel

import com.example.todolist.domain.model.TodoItem

data class TodoUiState(
    val todos: List<TodoItem> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)
