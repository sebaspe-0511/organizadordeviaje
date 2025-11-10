package com.example.organizadorviajes.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.organizadorviajes.data.remote.models.TripDto
import com.example.organizadorviajes.repositories.TripRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class TripViewModel : ViewModel() {

    private val repository = TripRepository()

    private val _trips = MutableStateFlow<List<TripDto>>(emptyList())
    val trips: StateFlow<List<TripDto>> = _trips

    private val _myTrips = MutableStateFlow<List<TripDto>>(emptyList())
    val myTrips: StateFlow<List<TripDto>> = _myTrips

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadAllTrips() {
        viewModelScope.launch {
            _error.value = null
            val result = repository.getAllTrips()
            result.onSuccess { _trips.value = it }
                .onFailure { _error.value = it.message }
        }
    }

    fun loadTripsByUser(username: String) {
        viewModelScope.launch {
            _error.value = null
            val result = repository.getTripsByUser(username)
            result.onSuccess { _myTrips.value = it }
                .onFailure { _error.value = it.message }
        }
    }

    fun createTrip(trip: TripDto) {
        viewModelScope.launch {
            _error.value = null
            val result = repository.createTrip(trip)
            result.onSuccess { loadTripsByUser(trip.username ?: "") }
                .onFailure { _error.value = it.message }
        }
    }

    fun updateTrip(id: Int, trip: TripDto) {
        viewModelScope.launch {
            _error.value = null
            val result = repository.updateTrip(id, trip)
            result.onSuccess { loadTripsByUser(trip.username ?: "") }
                .onFailure { _error.value = it.message }
        }
    }

    fun deleteTrip(id: Int, username: String) {
        viewModelScope.launch {
            _error.value = null
            val result = repository.deleteTrip(id)
            result.onSuccess { loadTripsByUser(username) }
                .onFailure { _error.value = it.message }
        }
    }
}