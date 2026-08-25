package com.example.mvvmdemo.domain.usecase

import com.example.mvvmdemo.domain.model.Vehicle
import com.example.mvvmdemo.domain.repository.UserRepository

class GetVehiclesUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(): List<Vehicle> {
        return repository.getVehicles()
    }
}
