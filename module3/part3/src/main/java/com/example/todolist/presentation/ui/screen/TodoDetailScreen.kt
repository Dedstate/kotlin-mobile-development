package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem

@Composable
fun TodoDetailScreen(todo: TodoItem?, loading: Boolean, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp).testTag("todo-detail"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        when {
            loading -> CircularProgressIndicator()
            todo == null -> Text("Задача не найдена")
            else -> {
                Text(todo.title, style = MaterialTheme.typography.headlineMedium)
                Text(todo.description)
                Text(if (todo.isCompleted) "Выполнена" else "Не выполнена")
            }
        }
        Button(onClick = onBack, modifier = Modifier.testTag("detail-back")) { Text("Назад") }
    }
}
