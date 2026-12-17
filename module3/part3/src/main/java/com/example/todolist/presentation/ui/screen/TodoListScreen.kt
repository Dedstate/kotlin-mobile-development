package com.example.todolist.presentation.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.todolist.presentation.viewmodel.TodoAction
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(
    state: TodoUiState,
    onOpen: (Int) -> Unit,
    onAction: (TodoAction) -> Unit
) {
    Text("Todo list — not implemented")
}
