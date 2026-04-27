package com.example.orderup.Screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun MiOrden(NavigationToNext: () -> Unit) {
    LazyColumn() {
        item {
            Text("Mi Orden")
        }
        item {
            Button(onClick = {NavigationToNext()}) {
                Text("Volver al menu")
            }
        }

    }
}