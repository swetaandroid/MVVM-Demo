package com.example.mvvmdemo.data.remote

import com.example.mvvmdemo.data.model.LanguageResponse
import com.example.mvvmdemo.data.model.VehicleResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
//    @GET("common/get-languages") // eDrive Customer
    @GET("common/language-list")
    suspend fun getLanguages(): Response<LanguageResponse>

    @GET("common/vehicle-list")
    suspend fun getVehicles(): Response<VehicleResponse>
}
