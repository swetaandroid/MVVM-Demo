package com.example.mvvmdemo.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mvvmdemo.domain.usecase.GetLanguagesUseCase
import com.example.mvvmdemo.domain.usecase.GetVehiclesUseCase

class UserViewModelFactory(
    private val getLanguagesUseCase: GetLanguagesUseCase,
    private val getVehiclesUseCase: GetVehiclesUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UserViewModel(getLanguagesUseCase, getVehiclesUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
