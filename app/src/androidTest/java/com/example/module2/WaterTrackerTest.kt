package com.example.module2

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    private fun drink(glasses: Int) {
        repeat(glasses) { compose.onNodeWithTag("add_water").performClick() }
    }

    private fun finishDay() {
        compose.onNodeWithTag("finish_day").performClick()
    }

    @Test
    fun addWaterButtonIncrementsBy250() {
        compose.onNodeWithText("+250 мл").assertIsDisplayed()
        compose.onNodeWithText("0 мл").assertIsDisplayed()
        drink(1)
        compose.onNodeWithText("250 мл").assertIsDisplayed()
        drink(2)
        compose.onNodeWithText("750 мл").assertIsDisplayed()
    }

    @Test
    fun finishDayResetsAmountAndCountsGoal() {
        compose.onNodeWithText("Завершить день").assertIsDisplayed()
        drink(6)
        compose.onNodeWithText("1500 мл").assertIsDisplayed()
        finishDay()
        compose.onNodeWithText("0 мл").assertIsDisplayed()
        compose.onNodeWithText("Дней подряд: 1").assertIsDisplayed()
    }

    @Test
    fun streakIncreasesAndResetsBelowGoal() {
        compose.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
        drink(6)
        finishDay()
        drink(7)
        finishDay()
        compose.onNodeWithText("Дней подряд: 2").assertIsDisplayed()
        drink(5)
        finishDay()
        compose.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
        compose.onNodeWithText("0 мл").assertIsDisplayed()
    }
}
