package com.ankush.jetpackcomposetask.customBottomBar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ankush.jetpackcomposetask.screens.HomeScreen

private val WhiteColor = Color.White
private val SelectedColor = Color(0xFFFF9800)
private val UnselectedColor = Color.Gray
private val DotColor = Color.Black

@Composable
fun CustomBottomBar(
    selectedItem: Int,
    onItemSelected: (Int) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        shadowElevation = 12.dp,
        color = WhiteColor
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            BottomAppBar(
                containerColor = Color.Transparent,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BottomBarItem(
                        icon = Icons.Default.Home,
                        selected = selectedItem == 0,
                        onClick = { onItemSelected(0) }
                    )

                    BottomBarItem(
                        icon = Icons.Default.MailOutline,
                        selected = selectedItem == 1,
                        onClick = { onItemSelected(1) }
                    )

                    Spacer(modifier = Modifier.width(56.dp))

                    BottomBarItem(
                        icon = Icons.Default.DateRange,
                        selected = selectedItem == 3,
                        onClick = { onItemSelected(3) }
                    )

                    BottomBarItem(
                        icon = Icons.Default.Person,
                        selected = selectedItem == 4,
                        onClick = { onItemSelected(4) }
                    )
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = -10.dp)
            ) {
                FloatingActionButton(
                    onClick = { onItemSelected(2) },
                    containerColor = if (selectedItem == 2) SelectedColor else DotColor,
                    contentColor = Color.White,
                    shape = CircleShape,
                    modifier = Modifier.size(50.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add",
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun BottomBarItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        IconButton(onClick = onClick) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) SelectedColor else UnselectedColor,
                modifier = Modifier
                    .size(28.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { onClick() }
            )
        }

        Box(
            modifier = Modifier
                .size(4.dp)
                .clip(CircleShape)
                .background(if (selected) DotColor else Color.Transparent)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BottomBarPreview() {
    var selected by remember { mutableIntStateOf(0) }

    MaterialTheme {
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
}
