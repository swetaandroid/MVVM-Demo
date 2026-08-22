package com.example.mvvmdemo.repository

import com.example.mvvmdemo.db.LanguageDao
import com.example.mvvmdemo.model.Language
import com.example.mvvmdemo.network.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class LanguageRepository(
    private val apiService: ApiService,
    private val languageDao: LanguageDao
) {
    val allLanguages: Flow<List<Language>> = languageDao.getAllLanguages()

    suspend fun refreshLanguages(): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getLanguages()
                if (response.isSuccessful) {
                    response.body()?.let {
                        languageDao.deleteAllLanguages()
                        languageDao.insertLanguages(it.payload)
                    }
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("API Error: ${response.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
