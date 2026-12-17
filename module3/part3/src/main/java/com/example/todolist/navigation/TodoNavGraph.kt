package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoNavGraph(viewModel: TodoViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    NavHost(navController, startDestination = "list", modifier = modifier) {
        composable("list") {
            TodoListScreen(
                state = state,
                onOpen = { id -> navController.navigate("detail/$id") },
                onAction = viewModel::onAction
            )
        }
        composable("detail/{id}", arguments = listOf(navArgument("id") { type = NavType.IntType })) { entry ->
            val id = entry.arguments?.getInt("id")
            TodoDetailScreen(state.todos.firstOrNull { it.id == id }, state.loading) {
                navController.popBackStack()
            }
        }
    }
}
