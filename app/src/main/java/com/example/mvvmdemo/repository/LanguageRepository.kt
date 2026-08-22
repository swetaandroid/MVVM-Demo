package com.example.mvvmdemo.repository

import com.example.mvvmdemo.model.LanguageResponse
import com.example.mvvmdemo.network.ApiService
import retrofit2.Response

class LanguageRepository(private val apiService: ApiService) {
    suspend fun getLanguages(): Response<LanguageResponse> {
        return apiService.getLanguages()
    }
}
