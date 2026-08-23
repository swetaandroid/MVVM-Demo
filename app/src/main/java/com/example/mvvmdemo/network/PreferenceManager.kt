package com.example.mvvmdemo.network

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

private const val DATASTORE_NAME = "MVVM_DEMO_PREF"
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = DATASTORE_NAME)

object Pref {

    private lateinit var dataStore: DataStore<Preferences>

    fun init(context: Context) {
        dataStore = context.applicationContext.dataStore
    }

    /**
     * Store String Value
     */
    fun setStringValue(key: String, value: String) = runBlocking {
        dataStore.edit { it[stringPreferencesKey(key)] = value }
    }

    /**
     * Retrieve String Value
     */
    fun getStringValue(key: String, defaultValue: String): String = runBlocking {
        dataStore.data.first()[stringPreferencesKey(key)] ?: defaultValue
    }

    /**
     * Store Integer Value
     */
    fun setIntValue(key: String, value: Int) = runBlocking {
        dataStore.edit { it[intPreferencesKey(key)] = value }
    }

    /**
     * Retrieve Integer Value
     */
    fun getIntValue(key: String, defaultValue: Int): Int = runBlocking {
        dataStore.data.first()[intPreferencesKey(key)] ?: defaultValue
    }

    /**
     * Store Float Value
     */
    fun setFloatValue(key: String, value: Float) = runBlocking {
        dataStore.edit { it[floatPreferencesKey(key)] = value }
    }

    /**
     * Retrieve Float Value
     */
    fun getFloatValue(key: String, defaultValue: Float): Float = runBlocking {
        dataStore.data.first()[floatPreferencesKey(key)] ?: defaultValue
    }

    /**
     * Store Boolean Value
     */
    fun setBooleanValue(key: String, value: Boolean) = runBlocking {
        dataStore.edit { it[booleanPreferencesKey(key)] = value }
    }

    /**
     * Retrieve Boolean Value
     */
    fun getBooleanValue(key: String, defaultValue: Boolean): Boolean = runBlocking {
        dataStore.data.first()[booleanPreferencesKey(key)] ?: defaultValue
    }

    /**
     * Remove specific key
     */
    fun remove(key: String) = runBlocking {
        dataStore.edit { it.remove(stringPreferencesKey(key)) }
    }

    /**
     * Clear all preferences
     */
    fun clearAllPref() = runBlocking {
        dataStore.edit { it.clear() }
    }

    // Preference Keys
    const val PREF_LANGUAGE_CODE: String = "PREF_LANGUAGE_CODE"
    const val PREF_CUSTOMER_NAME: String = "PREF_CUSTOMER_NAME"
}