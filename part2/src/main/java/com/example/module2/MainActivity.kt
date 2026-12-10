package com.example.module2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.module2.ui.theme.Module2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module2Theme { ModuleScreen() }
        }
    }
}

@Composable
fun ModuleScreen() {
    var screen by rememberSaveable { mutableIntStateOf(2) }
    val stateHolder = rememberSaveableStateHolder()
    Scaffold { padding ->
        Column(Modifier
            .fillMaxSize()
            .padding(padding)) {
            TabRow(selectedTabIndex = screen) {
                listOf("Задание 6", "Задание 7", "Задание 8").forEachIndexed { index, title ->
                    Tab(
                        selected = screen == index,
                        onClick = { screen = index },
                        text = { Text(title) })
                }
            }
            when (screen) {
                0 -> Column(
                    Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    CornerCircle()
                    StretchedCircle()
                }

                1 -> Column(
                    Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(8.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    ContactColumn()
                    ContactListColumn()
                    ContactRow()
                }

                2 -> stateHolder.SaveableStateProvider("water_tracker") {
                    WaterTracker(Modifier.weight(1f))
                }
            }
        }
    }
}
