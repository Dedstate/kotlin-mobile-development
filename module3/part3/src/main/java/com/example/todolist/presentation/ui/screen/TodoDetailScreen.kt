package com.example.todolist.presentation.ui.screen

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(todo: TodoItem?, loading: Boolean, onBack: () -> Unit) {
    Text("Todo details — not implemented")
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun TodoDetailScreenPreview() {
    MaterialTheme {
        TodoDetailScreen(
            todo = TodoItem(1, "Купить молоко", "2 литра", false),
            loading = false,
            onBack = {}
        )
    }
}
