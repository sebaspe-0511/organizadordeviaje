package com.example.organizadorviajes.repositories

import com.example.organizadorviajes.data.remote.models.TripDto
import com.example.organizadorviajes.data.remote.retrofit.RetrofitInstance

class TripRepository {

    suspend fun getAllTrips(): Result<List<TripDto>> {
        return try {
            val response = RetrofitInstance.api.getAllTrips()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTripsByUser(username: String): Result<List<TripDto>> {
        return try {
            val response = RetrofitInstance.api.getTripsByUser(username)
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception("Error ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun createTrip(trip: TripDto): Result<TripDto> {
        return try {
            val response = RetrofitInstance.api.createTrip(trip)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Respuesta vacía o error ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateTrip(id: Int, trip: TripDto): Result<TripDto> {
        return try {
            val response = RetrofitInstance.api.updateTrip(id, trip)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Respuesta vacía o error ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteTrip(id: Int): Result<Unit> {
        return try {
            val response = RetrofitInstance.api.deleteTrip(id)
            if (response.isSuccessful) {
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}