package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {
    override fun observeTodos(): Flow<List<TodoItem>> =
        TODO("Observe tasks and map DTOs to domain models")

    override suspend fun toggleTodo(id: Int) {
        TODO("Update the selected task")
    }
}
