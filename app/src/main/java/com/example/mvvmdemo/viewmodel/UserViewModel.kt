package com.example.mvvmdemo.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmdemo.model.Language
import com.example.mvvmdemo.model.Vehicle
import com.example.mvvmdemo.repository.UserRepository
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class UserViewModel(private val repository: UserRepository) : ViewModel() {

    private val _languageState = MutableLiveData<UiState<List<Language>>>()
    val languageState: LiveData<UiState<List<Language>>> = _languageState

    fun fetchLanguages() {
        _languageState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val response = repository.getLanguages()
                if (response.isSuccessful) {
                    val languages = response.body()?.payload ?: emptyList()
                    _languageState.postValue(UiState.Success(languages))
                } else {
                    _languageState.postValue(UiState.Error("Error: ${response.message()}"))
                }
            } catch (e: Exception) {
                _languageState.postValue(UiState.Error("Exception: ${e.localizedMessage}"))
            }
        }
    }

    private val _vehicleState = MutableLiveData<UiState<List<Vehicle>>>()
    val vehicleState: LiveData<UiState<List<Vehicle>>> = _vehicleState

    fun fetchVehicles() {
        _vehicleState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val response = repository.getVehicles()
                if (response.isSuccessful) {
                    val vehicles = response.body()?.payload ?: emptyList()
                    _vehicleState.postValue(UiState.Success(vehicles))
                } else {
                    _vehicleState.postValue(UiState.Error("Error: ${response.message()}"))
                }
            } catch (e: Exception) {
                _vehicleState.postValue(UiState.Error("Exception: ${e.localizedMessage}"))
            }
        }
    }
}
