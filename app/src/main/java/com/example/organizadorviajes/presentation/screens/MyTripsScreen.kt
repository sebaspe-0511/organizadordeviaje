package com.example.organizadorviajes.presentation.screens

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.organizadorviajes.presentation.viewmodels.TripViewModel

@Composable
fun MyTripsScreen(
    navController: NavController,
    tripViewModel: TripViewModel,
    username: String
) {
    val myTrips by tripViewModel.myTrips.collectAsState()
    val error by tripViewModel.error.collectAsState()

    // Validación: solo cargar si el username es válido
    LaunchedEffect(username) {
        if (username.isNotBlank()) {
            tripViewModel.loadTripsByUser(username)
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Mis viajes: $username",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("edituser/$username") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Editar usuario")
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Mostrar error si el username está vacío
            if (username.isBlank()) {
                Text(
                    text = "Error: nombre de usuario no válido",
                    color = MaterialTheme.colorScheme.error
                )
                return@Column
            }

            // Mostrar error si la API falló
            if (error != null) {
                Text(
                    text = "Error: $error",
                    color = MaterialTheme.colorScheme.error
                )
            }

            LazyColumn {
                items(myTrips) { trip ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "Nombre: ${trip.name ?: "Sin nombre"}")
                            Text(text = "Ciudad: ${trip.country ?: "Desconocida"}")

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                trip.id?.let { id ->
                                    val encodedName = Uri.encode(trip.name ?: "")
                                    val encodedCountry = Uri.encode(trip.country ?: "")
                                    val encodedUsername = Uri.encode(trip.username ?: "")
                                    Button(onClick = {
                                        navController.navigate(
                                            "edit?id=$id&name=$encodedName&country=$encodedCountry&username=$encodedUsername"
                                        )
                                    }) {
                                        Text("Editar")
                                    }
                                }

                                Button(
                                    onClick = {
                                        trip.id?.let {
                                            tripViewModel.deleteTrip(it, trip.username ?: "")
                                        }
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.error
                                    )
                                ) {
                                    Text("Eliminar")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}