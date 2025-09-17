package com.tuapp.ui

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigationExample() {
    val items = listOf("Home", "Profile", "Settings")
    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                selected = item == "Home",
                onClick = { /* TODO: cambiar de pantalla */ },
                label = { Text(item) },
                icon = {}
            )
        }
    }
}
