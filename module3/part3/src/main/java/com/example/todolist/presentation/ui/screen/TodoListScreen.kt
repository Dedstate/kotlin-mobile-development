package com.example.todolist.presentation.ui.screen

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.todolist.domain.model.TodoItem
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

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun TodoListScreenPreview() {
    MaterialTheme {
        TodoListScreen(
            state = TodoUiState(
                todos = listOf(
                    TodoItem(1, "Купить молоко", "2 литра", false),
                    TodoItem(2, "Позвонить маме", "Спросить про выходные", true)
                )
            ),
            onOpen = {},
            onAction = {}
        )
    }
}
