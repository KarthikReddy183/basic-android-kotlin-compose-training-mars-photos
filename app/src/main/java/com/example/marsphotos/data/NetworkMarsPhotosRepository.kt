package com.example.marsphotos.data


import com.example.marsphotos.network.MarsApiService
import com.example.marsphotos.network.MarsPhoto

class NetworkMarsPhotosRepository(private val apiService: MarsApiService) : MarsPhotosRepository {

    override suspend fun getMarsPhotos(): List<MarsPhoto> {
        return apiService.getMarsPhotos()
    }
}