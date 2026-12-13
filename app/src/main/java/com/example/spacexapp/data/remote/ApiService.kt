package com.example.spacexapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("v4/launches")
    suspend fun getLaunches(): List<LaunchDto>

    @GET("v4/launches/{id}")
    suspend fun getLaunchById(@Path("id") id: String): LaunchDto
}