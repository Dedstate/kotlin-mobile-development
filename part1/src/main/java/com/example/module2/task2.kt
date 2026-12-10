package com.example.module2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.module2.ui.theme.Module2Theme

@Preview(
    name = "Portrait",
    device = "spec:parent=pixel_5,orientation=portrait",
    showSystemUi = true
)
@Preview(
    name = "Landscape",
    device = "spec:parent=pixel_5,orientation=landscape",
    showSystemUi = true
)
@Composable
fun HelloPreview() {
    Module2Theme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Hello("Android", Modifier.padding(innerPadding))
        }
    }
}

@Preview(
    name = "Round", device = "spec:width=200dp,height=200dp,dpi=320,isRound=true",
    showSystemUi = true, showBackground = true, backgroundColor = 0xFFFFFF00
)
@Composable
fun HelloRoundPreview() {
    Module2Theme {
        Box(Modifier
            .fillMaxSize()
            .background(Color.Yellow), contentAlignment = Alignment.Center) {
            Hello("Android")
        }
    }
}
