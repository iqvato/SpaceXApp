package com.example.spacexapp.data.repository

import com.example.spacexapp.data.Result
import com.example.spacexapp.data.local.LaunchDao
import com.example.spacexapp.data.local.LaunchEntity
import com.example.spacexapp.data.remote.ApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class LaunchRepository(
    private val apiService: ApiService,
    private val launchDao: LaunchDao
) {
    fun getLaunches(): Flow<Result<List<LaunchEntity>>> = flow {
        val cached = launchDao.getLaunches()
        if (cached.isNotEmpty()) emit(Result.Success(cached))
        try {
            val response = apiService.getLaunches()
            val entities = response.results.map {
                LaunchEntity(
                    id = it.id,
                    name = it.name,
                    dateUtc = it.net,
                    details = it.mission?.description,
                    patchImageUrl = it.image
                )
            }
            launchDao.insertLaunches(entities)
            emit(Result.Success(launchDao.getLaunches()))
        } catch (e: Exception) {
            if (cached.isEmpty()) emit(Result.Error(e.message ?: "Network Error"))
        }
    }

    fun getLaunchById(id: String): Flow<Result<LaunchEntity>> = flow {
        val cached = launchDao.getLaunchById(id)
        if (cached != null) emit(Result.Success(cached))
        try {
            val response = apiService.getLaunchById(id)
            val entity = LaunchEntity(
                id = response.id,
                name = response.name,
                dateUtc = response.net,
                details = response.mission?.description,
                patchImageUrl = response.image
            )
            launchDao.insertLaunches(listOf(entity))
            emit(Result.Success(entity))
        } catch (e: Exception) {
            if (cached == null) emit(Result.Error(e.message ?: "Network Error"))
        }
    }
}
