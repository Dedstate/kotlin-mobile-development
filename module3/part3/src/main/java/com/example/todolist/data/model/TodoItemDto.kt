package com.example.todolist.data.model

import com.example.todolist.domain.model.TodoItem

data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)

internal fun TodoItemDto.toDomain() = TodoItem(id, title, description, isCompleted)
