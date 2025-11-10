package com.example.organizadorviajes.data.remote.retrofit

import com.example.organizadorviajes.data.remote.services.TripService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    val api: TripService by lazy {
        Retrofit.Builder()
            .baseUrl("https://apipractico3.jmacboy.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TripService::class.java)
    }
}