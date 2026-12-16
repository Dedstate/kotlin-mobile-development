package com.example.todolist

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoAppTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    private fun awaitTodos() {
        compose.waitUntil(timeoutMillis = 10_000) {
            compose.onAllNodesWithTag("todo-1", useUnmergedTree = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun allThreeJsonTasksAreDisplayed() {
        awaitTodos()
        listOf("Купить молоко", "Позвонить маме", "Сделать ДЗ по Android").forEach { title ->
            compose.onNodeWithText(title, useUnmergedTree = true).assertIsDisplayed()
        }
    }

    @Test
    fun checkboxChangesCompletionStatus() {
        awaitTodos()
        val checkbox = compose.onNodeWithTag("checkbox-1", useUnmergedTree = true)
        checkbox.assertIsOff().performClick()
        compose.waitUntil(timeoutMillis = 5_000) {
            compose.onAllNodes(hasTestTag("checkbox-1") and isOn(), useUnmergedTree = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        checkbox.assertIsOn().performClick()
        compose.waitUntil(timeoutMillis = 5_000) {
            compose.onAllNodes(hasTestTag("checkbox-1") and isOff(), useUnmergedTree = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
        checkbox.assertIsOff()
    }

    @Test
    fun navigateFromListToDetailAndBack() {
        awaitTodos()
        compose.onNodeWithTag("todo-1").performClick()
        compose.onNodeWithTag("todo-detail").assertIsDisplayed()
        compose.onNodeWithText("Купить молоко").assertIsDisplayed()
        compose.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        compose.onNodeWithText("Не выполнена").assertIsDisplayed()
        compose.onNodeWithTag("detail-back").performClick()
        compose.onNodeWithTag("todo-list").assertIsDisplayed()
        compose.onNodeWithTag("todo-1").assertIsDisplayed()
    }
}
