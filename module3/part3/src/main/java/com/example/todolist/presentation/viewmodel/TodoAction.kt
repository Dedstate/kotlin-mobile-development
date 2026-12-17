package com.example.todolist.presentation.viewmodel

sealed interface TodoAction {
    data object Refresh : TodoAction
    data class Toggle(val id: Int) : TodoAction
}
