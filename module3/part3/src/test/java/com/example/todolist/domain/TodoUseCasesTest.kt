package com.example.todolist.domain

import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test

class TodoUseCasesTest {
    private val source = listOf(
        TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    private val repository = TodoRepositoryImpl({ source }, Dispatchers.Unconfined)
    private val getTodos = GetTodosUseCase(repository)
    private val toggleTodo = ToggleTodoUseCase(repository)

    @Test
    fun getTodosReturnsThreeTasks() = runBlocking {
        val todos = getTodos()
        assertEquals(3, todos.size)
        assertEquals(listOf(1, 2, 3), todos.map { it.id })
        assertEquals(source.map { it.title }, todos.map { it.title })
        assertEquals(source.map { it.isCompleted }, todos.map { it.isCompleted })
    }

    @Test
    fun toggleTodoChangesOnlySelectedTaskAndCanBeReversed() = runBlocking {
        val before = getTodos()
        toggleTodo(1)
        val after = getTodos()
        assertTrue(after.first { it.id == 1 }.isCompleted)
        assertEquals(before.filter { it.id != 1 }, after.filter { it.id != 1 })
        toggleTodo(1)
        assertFalse(getTodos().first { it.id == 1 }.isCompleted)
        assertEquals(before, getTodos())
    }
}
