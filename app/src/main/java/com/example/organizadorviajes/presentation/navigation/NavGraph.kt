package com.example.organizadorviajes.presentation.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.organizadorviajes.presentation.screens.*
import com.example.organizadorviajes.presentation.viewmodels.TripViewModel

@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun NavGraph(tripViewModel: TripViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController = navController)
        }

        composable("triplist/{username}") {
            val username = it.arguments?.getString("username") ?: ""
            TripListScreen(navController, tripViewModel, username)
        }

        composable("mytrips/{username}") {
            val username = it.arguments?.getString("username") ?: ""
            MyTripsScreen(navController, tripViewModel, username)
        }

        composable("create/{username}") {
            val username = it.arguments?.getString("username") ?: ""
            CreateTripScreen(navController, tripViewModel, username)
        }

        composable(
            route = "edit?id={id}&name={name}&country={country}&username={username}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType },
                navArgument("name") { type = NavType.StringType },
                navArgument("country") { type = NavType.StringType },
                navArgument("username") { type = NavType.StringType }
            )
        ) {
            val id = it.arguments?.getInt("id") ?: return@composable
            val name = it.arguments?.getString("name") ?: ""
            val country = it.arguments?.getString("country") ?: ""
            val username = it.arguments?.getString("username") ?: ""

            EditTripScreen(
                navController = navController,
                tripViewModel = tripViewModel,
                tripId = id,
                initialName = name,
                initialCountry = country,
                username = username
            )
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(
                navArgument("id") { type = NavType.StringType }
            )
        ) {
            val id = it.arguments?.getString("id")?.toIntOrNull()
            val trip = tripViewModel.trips.value.find { it.id == id }
            if (trip != null) {
                TripDetailScreen(navController = navController, trip = trip)
            }
        }
    }
}