package com.example.module2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private const val GLASS_ML = 250
private const val DAILY_GOAL_ML = 1500

@Composable
fun WaterTracker(modifier: Modifier = Modifier) {
    var waterCount by rememberSaveable { mutableIntStateOf(0) }
    var streak by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Трекер воды", fontSize = 32.sp, fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.height(48.dp))
        Text(
            "$waterCount мл", Modifier.testTag("water_amount"), fontSize = 48.sp,
            fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = { waterCount += GLASS_ML }, modifier = Modifier.testTag("add_water")) {
            Text("+250 мл", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Button(onClick = {
            streak = if (waterCount >= DAILY_GOAL_ML) streak + 1 else 0
            waterCount = 0
        }, modifier = Modifier.testTag("finish_day")) {
            Text("Завершить день")
        }
        Spacer(Modifier.height(16.dp))
        Text("Дней подряд: $streak", Modifier.testTag("streak"), textAlign = TextAlign.Center)
    }
}

@Preview(showBackground = true)
@Composable
fun WaterTrackerPreview() {
    MaterialTheme { WaterTracker() }
}
