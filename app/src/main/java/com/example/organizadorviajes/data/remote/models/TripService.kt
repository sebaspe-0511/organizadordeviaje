package com.example.organizadorviajes.data.remote.services

import com.example.organizadorviajes.data.remote.models.TripDto
import retrofit2.Response
import retrofit2.http.*

interface TripService {

    @GET("trips")
    suspend fun getAllTrips(): Response<List<TripDto>>

    @GET("trips/{username}")
    suspend fun getTripsByUser(@Path("username") username: String): Response<List<TripDto>>

    @POST("trips")
    suspend fun createTrip(@Body trip: TripDto): Response<TripDto>

    @PUT("trips/{id}")
    suspend fun updateTrip(@Path("id") id: Int, @Body trip: TripDto): Response<TripDto>

    @DELETE("trips/{id}")
    suspend fun deleteTrip(@Path("id") id: Int): Response<Unit>
}

//define los metodos http que la app necesita interactuar con el api