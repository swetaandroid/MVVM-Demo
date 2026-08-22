package com.example.mvvmdemo.network

import com.example.mvvmdemo.model.LanguageResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("common/get-languages")
    suspend fun getLanguages(): Response<LanguageResponse>
}
