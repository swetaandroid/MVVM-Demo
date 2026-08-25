package com.example.mvvmdemo.domain.usecase

import com.example.mvvmdemo.domain.model.Language
import com.example.mvvmdemo.domain.repository.UserRepository

class GetLanguagesUseCase(private val repository: UserRepository) {
    suspend operator fun invoke(): List<Language> {
        return repository.getLanguages()
    }
}
