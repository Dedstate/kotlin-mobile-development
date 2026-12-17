package com.example.todolist.presentation.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoRow(todo: TodoItem, onOpen: () -> Unit, onToggle: () -> Unit) {
    Text("Todo row — not implemented")
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun TodoRowPreview() {
    MaterialTheme {
        TodoRow(
            todo = TodoItem(1, "Купить молоко", "2 литра", false),
            onOpen = {},
            onToggle = {}
        )
    }
}
