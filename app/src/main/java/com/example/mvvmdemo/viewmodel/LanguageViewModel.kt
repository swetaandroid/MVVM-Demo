package com.example.mvvmdemo.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.mvvmdemo.model.Language
import com.example.mvvmdemo.repository.LanguageRepository
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class LanguageViewModel(private val repository: LanguageRepository) : ViewModel() {

    // Offline-first: Observe data from local database
    val languages: LiveData<List<Language>> = repository.allLanguages.asLiveData()

    private val _refreshState = MutableLiveData<UiState<Unit>>()
    val refreshState: LiveData<UiState<Unit>> = _refreshState

    fun refreshLanguages() {
        _refreshState.value = UiState.Loading
        viewModelScope.launch {
            val result = repository.refreshLanguages()
            if (result.isSuccess) {
                _refreshState.postValue(UiState.Success(Unit))
            } else {
                _refreshState.postValue(UiState.Error(result.exceptionOrNull()?.message ?: "Unknown error"))
            }
        }
    }
}
