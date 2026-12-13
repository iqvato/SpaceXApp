package com.example.spacexapp.data.remote

data class LaunchDto(
    val id: String,
    val name: String,
    val date_utc: String,
    val details: String?,
    val links: LinksDto
)

data class LinksDto(
    val patch: PatchDto?
)

data class PatchDto(
    val small: String?
)