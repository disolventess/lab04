package com.tuapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LazyColumnExample() {
    val itemsList = listOf("Item 1", "Item 2", "Item 3")
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)) // Fondo claro
    ) {
        items(itemsList) { item ->
            Text(
                text = item,
                fontSize = 22.sp,                   // Tamaño de letra más grande
                fontWeight = FontWeight.Bold,       // Texto en negrita
                color = MaterialTheme.colorScheme.primary, // Color del tema
                modifier = Modifier.padding(12.dp)  // Espaciado interno
            )
        }
    }
}
