package com.ankush.jetpackcomposetask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ankush.jetpackcomposetask.customBottomBar.CustomBottomBar
import com.ankush.jetpackcomposetask.screens.HomeScreen
import com.ankush.jetpackcomposetask.ui.theme.JetpackComposeTaskTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShowCustomBottomBar()
            }
    }
}

@Preview
@Composable
fun ShowCustomBottomBar() {
    var selected by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            CustomBottomBar(
                selectedItem = selected,
                onItemSelected = { selected = it }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            HomeScreen()
        }
    }
}