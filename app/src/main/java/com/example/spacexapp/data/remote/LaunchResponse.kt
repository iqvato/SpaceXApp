package com.example.spacexapp.data.remote

data class LaunchResponse(
    val results: List<LaunchDto>
)

data class LaunchDto(
    val id: String,
    val name: String,
    val net: String,
    val mission: MissionDto?,
    val image: String?
)

data class MissionDto(
    val description: String?
)
