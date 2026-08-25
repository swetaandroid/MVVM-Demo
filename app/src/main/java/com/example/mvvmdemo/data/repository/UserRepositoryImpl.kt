package com.example.mvvmdemo.data.repository

import com.example.mvvmdemo.data.model.toDomain
import com.example.mvvmdemo.data.remote.ApiService
import com.example.mvvmdemo.domain.model.Language
import com.example.mvvmdemo.domain.model.Vehicle
import com.example.mvvmdemo.domain.repository.UserRepository

class UserRepositoryImpl(private val apiService: ApiService) : UserRepository {
    override suspend fun getLanguages(): List<Language> {
        val response = apiService.getLanguages()
        if (response.isSuccessful) {
            return response.body()?.payload?.map { it.toDomain() } ?: emptyList()
        } else {
            throw Exception(response.message())
        }
    }

    override suspend fun getVehicles(): List<Vehicle> {
        val response = apiService.getVehicles()
        if (response.isSuccessful) {
            return response.body()?.payload?.map { it.toDomain() } ?: emptyList()
        } else {
            throw Exception(response.message())
        }
    }
}
