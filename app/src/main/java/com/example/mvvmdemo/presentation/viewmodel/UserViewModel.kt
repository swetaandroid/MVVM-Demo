package com.example.mvvmdemo.presentation.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmdemo.domain.model.Language
import com.example.mvvmdemo.domain.model.Vehicle
import com.example.mvvmdemo.domain.usecase.GetLanguagesUseCase
import com.example.mvvmdemo.domain.usecase.GetVehiclesUseCase
import kotlinx.coroutines.launch

class UserViewModel(
    private val getLanguagesUseCase: GetLanguagesUseCase,
    private val getVehiclesUseCase: GetVehiclesUseCase
) : ViewModel() {

    private val _languageState = MutableLiveData<UiState<List<Language>>>()
    val languageState: LiveData<UiState<List<Language>>> = _languageState

    fun fetchLanguages() {
        _languageState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val languages = getLanguagesUseCase()
                _languageState.postValue(UiState.Success(languages))
            } catch (e: Exception) {
                _languageState.postValue(UiState.Error(e.localizedMessage ?: "Unknown Error"))
            }
        }
    }


    private val _vehicleState = MutableLiveData<UiState<List<Vehicle>>>()
    val vehicleState: LiveData<UiState<List<Vehicle>>> = _vehicleState

    fun fetchVehicles() {
        _vehicleState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val vehicles = getVehiclesUseCase()
                _vehicleState.postValue(UiState.Success(vehicles))
            } catch (e: Exception) {
                _vehicleState.postValue(UiState.Error(e.localizedMessage ?: "Unknown Error"))
            }
        }
    }
}
