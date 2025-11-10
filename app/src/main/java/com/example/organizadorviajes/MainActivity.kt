package com.example.organizadorviajes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.organizadorviajes.presentation.navigation.NavGraph
import com.example.organizadorviajes.presentation.viewmodels.TripViewModel
import com.example.organizadorviajes.ui.theme.OrganizadorviajesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OrganizadorviajesTheme {
                Surface(
                    modifier = Modifier,
                    color = MaterialTheme.colorScheme.background
                ) {
                    val tripViewModel: TripViewModel = viewModel()
                    NavGraph(tripViewModel = tripViewModel)
                }
            }
        }
    }
}