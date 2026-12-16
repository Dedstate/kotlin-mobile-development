package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.ui.component.TodoRow
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
fun TodoListScreen(
    state: TodoUiState,
    onOpen: (Int) -> Unit,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp).testTag("todo-list")) {
        Text("Список задач", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        if (state.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.error?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
            Button(onClick = onRetry) { Text("Повторить") }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(state.todos, key = { it.id }) { todo ->
                TodoRow(todo, { onOpen(todo.id) }, { onToggle(todo.id) })
            }
        }
    }
}
