package com.example.organizadorviajes.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.organizadorviajes.data.remote.models.TripDto
import com.example.organizadorviajes.presentation.viewmodels.TripViewModel

@Composable
fun EditTripScreen(
    navController: NavController,
    tripViewModel: TripViewModel,
    tripId: Int,
    initialName: String,
    initialCountry: String,
    username: String
) {
    var name by remember { mutableStateOf(initialName) }
    var country by remember { mutableStateOf(initialCountry) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Editar viaje", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre del lugar") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                value = country,
                onValueChange = { country = it }, // este onValueChange actualiza el estado al editar
                label = { Text("Ciudad") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val updatedTrip = TripDto(
                        id = tripId,
                        username = username,
                        name = name.trim(),
                        country = country.trim()
                    )
                    tripViewModel.updateTrip(tripId, updatedTrip)
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar cambios")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EditTripScreenPreview() {
    val fakeNavController = rememberNavController()
    val fakeViewModel = TripViewModel()

    EditTripScreen(
        navController = fakeNavController,
        tripViewModel = fakeViewModel,
        tripId = 1,
        initialName = "ViajeAstral",
        initialCountry = "Salar de Uyuni, Bolivia",
        username = "sebastian"
    )
}
