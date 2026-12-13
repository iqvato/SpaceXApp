package com.example.spacexapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "launches")
data class LaunchEntity(
    @PrimaryKey val id: String,
    val name: String,
    val dateUtc: String,
    val details: String?,
    val patchImageUrl: String?
)