package com.example.spacexapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("launch/previous/")
    suspend fun getLaunches(@Query("limit") limit: Int = 20): LaunchResponse

    @GET("launch/{id}/")
    suspend fun getLaunchById(@Path("id") id: String): LaunchDto
}
