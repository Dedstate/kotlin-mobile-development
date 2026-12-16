package com.example.todolist.data.repository

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.model.toDomain
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val loadTodos: () -> List<TodoItemDto>,
    private val ioDispatcher: CoroutineDispatcher = Dispatchers.IO
) : TodoRepository {
    private val mutex = Mutex()
    private var cached: List<TodoItem>? = null

    private suspend fun loadIfNeeded(): List<TodoItem> =
        cached ?: withContext(ioDispatcher) {
            loadTodos().map { it.toDomain() }
        }.also { cached = it }

    override suspend fun getTodos(): List<TodoItem> =
        mutex.withLock { loadIfNeeded().toList() }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            cached = loadIfNeeded().map {
                if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it
            }
        }
    }
}
