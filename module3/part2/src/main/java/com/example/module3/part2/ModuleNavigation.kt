package com.example.module3.part2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun ModuleNavigation(
    width: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
    counter: CounterViewModel = viewModel()
) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "Home", modifier = modifier.fillMaxSize()) {
        composable("Home") {
            AdaptiveHome(width, counter.count, counter::increment) {
                navController.navigate("Details")
            }
        }
        composable("Details") {
            Column(
                Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Details", style = MaterialTheme.typography.headlineMedium)
                Text("This screen demonstrates Navigation Compose.")
                Button(onClick = { navController.popBackStack() }) { Text("Back") }
            }
        }
    }
}

@Composable
fun AdaptiveHome(
    width: WindowWidthSizeClass,
    count: Int,
    onIncrement: () -> Unit,
    onDetails: () -> Unit
) {
    val modifier = Modifier.fillMaxSize().padding(16.dp)
    when (width) {
        WindowWidthSizeClass.Compact -> Column(
            modifier.verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CounterPanel(count, onIncrement, Modifier.fillMaxWidth())
            DetailsPanel(onDetails, Modifier.fillMaxWidth())
        }
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(
            modifier.verticalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CounterPanel(count, onIncrement, Modifier.weight(1f))
            DetailsPanel(onDetails, Modifier.weight(1f))
        }
        else -> Column(modifier.verticalScroll(rememberScrollState())) {
            CounterPanel(count, onIncrement, Modifier.fillMaxWidth())
            DetailsPanel(onDetails, Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun CounterPanel(count: Int, onIncrement: () -> Unit, modifier: Modifier) {
    Card(modifier) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Home — Counter", style = MaterialTheme.typography.titleLarge)
            Text("Count: $count", style = MaterialTheme.typography.headlineLarge)
            Button(onClick = onIncrement) { Text("Increment") }
            Text("Rotate the device to verify that the counter survives recreation.")
        }
    }
}

@Composable
private fun DetailsPanel(onDetails: () -> Unit, modifier: Modifier) {
    Card(modifier) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Navigation", style = MaterialTheme.typography.titleLarge)
            Text("One column on compact windows; two on medium and expanded windows.")
            Button(onClick = onDetails) { Text("Open details") }
        }
    }
}
