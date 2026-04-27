package com.example.orderup.Screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.orderup.Datos.Producto
import com.example.orderup.Datos.menu

@Composable
fun MenuPupusasBebidas(NavigationToNext: () -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize(),) {
        item {
            Text("MENU")
        }
        item {
            Button(onClick = {NavigationToNext()}) {
                Text("Siguiemte")
            }
        }
        item {

        }
    }
}

@Composable
fun MenuCard(producto: Producto, modifier: Modifier) {
    Card(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Menu")
        }
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                
            }
        }
    }
}