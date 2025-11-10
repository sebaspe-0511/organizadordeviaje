package com.example.organizadorviajes.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.organizadorviajes.data.remote.models.TripDto
import com.example.organizadorviajes.presentation.viewmodels.TripViewModel

@Composable
fun CreateTripScreen(
    navController: NavController,
    tripViewModel: TripViewModel,
    username: String
) {
    var name by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Nuevo viaje", style = MaterialTheme.typography.headlineMedium)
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
                onValueChange = { country = it },
                label = { Text("Ciudad") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val trip = TripDto(
                        id = null,
                        username = username,
                        name = name.trim(),
                        country = country.trim()
                    )
                    tripViewModel.createTrip(trip)
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Crear viaje")
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun CreateTripScreenPreview() {
    val fakeNavController = rememberNavController()
    val fakeViewModel = TripViewModel()
    val fakeUsername = "sebastian"

    CreateTripScreen(
        navController = fakeNavController,
        tripViewModel = fakeViewModel,
        username = fakeUsername
    )
}