package com.example.module3.part1

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.module3.part1.ui.theme.CourseTheme

data class CatalogItem(val title: String, val description: String, @DrawableRes val image: Int)

private val catalog = listOf(
    CatalogItem("Mercury", "The smallest planet", R.drawable.planet),
    CatalogItem("Venus", "A world of dense clouds", R.drawable.sun),
    CatalogItem("Earth", "Our home in the Solar System", R.drawable.planet),
    CatalogItem("Mars", "The red planet", R.drawable.sun),
    CatalogItem("Jupiter", "The largest planet", R.drawable.rings),
    CatalogItem("Saturn", "A planet with spectacular rings", R.drawable.rings),
    CatalogItem("Uranus", "An ice giant tilted on its side", R.drawable.planet),
    CatalogItem("Neptune", "The distant blue planet", R.drawable.planet)
)

@Composable
fun CatalogScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Solar System", style = MaterialTheme.typography.headlineLarge) }
        items(catalog, key = { it.title }) { item ->
            Card(Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Image(
                        painter = painterResource(item.image),
                        contentDescription = null,
                        modifier = Modifier.size(88.dp).clip(MaterialTheme.shapes.small)
                    )
                    Column(Modifier.weight(1f)) {
                        Text(item.title, style = MaterialTheme.typography.titleLarge)
                        Text(item.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Preview(
    name = "Light theme",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Preview(
    name = "Dark theme",
    showBackground = true,
    widthDp = 360,
    heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
private fun CatalogScreenPreview() {
    CourseTheme {
        Scaffold { padding ->
            CatalogScreen(Modifier.padding(padding))
        }
    }
}
