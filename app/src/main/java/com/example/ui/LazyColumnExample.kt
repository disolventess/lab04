package com.tuapp.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun LazyColumnExample() {
    val itemsList = listOf("Item 1", "Item 2", "Item 3")
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(itemsList) { item ->
            Text(text = item)
        }
    }
}
