package com.example.organizadorviajes.presentation.screens

import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.organizadorviajes.presentation.viewmodels.TripViewModel

@Composable
fun TripListScreen(
    navController: NavController,
    tripViewModel: TripViewModel,
    username: String
) {
    val trips by tripViewModel.trips.collectAsState()
    val error by tripViewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        tripViewModel.loadAllTrips()
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Todos los viajes", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            if (error != null) {
                Text(text = "Error: $error", color = MaterialTheme.colorScheme.error)
            }

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(trips) { trip ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                            .clickable {
                                val encodedId = Uri.encode(trip.id.toString())
                                navController.navigate("detail/$encodedId")
                            },
                        shape = MaterialTheme.shapes.medium,
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Nombre: ${trip.name ?: "Sin nombre"}")
                            Text(text = "Ciudad: ${trip.country ?: "Desconocida"}")
                            Text(text = "Usuario: ${trip.username ?: "Anónimo"}")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = { navController.navigate("mytrips/$username") },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Mis viajes")
                }
                Button(
                    onClick = { navController.navigate("create/$username") },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Crear viaje")
                }
            }
        }
    }
}