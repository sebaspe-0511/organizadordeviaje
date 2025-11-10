package com.example.organizadorviajes.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.organizadorviajes.data.remote.models.TripDto

@Composable
fun TripDetailScreen(
    navController: NavController,
    trip: TripDto
) {
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = trip.name ?: "Sin nombre",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Ciudad: ${trip.country ?: "Desconocida"}")
            Text(text = "Usuario: ${trip.username ?: "Anónimo"}")

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text("Volver")
            }
        }
    }
}