package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> =
        TODO("Load tasks and map DTOs to domain models")

    override suspend fun toggleTodo(id: Int) {
        TODO("Update the selected task")
    }
}
