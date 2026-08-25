package com.example.mvvmdemo.domain.repository

import com.example.mvvmdemo.domain.model.Language
import com.example.mvvmdemo.domain.model.Vehicle

interface UserRepository {
    suspend fun getLanguages(): List<Language>
    suspend fun getVehicles(): List<Vehicle>
}
