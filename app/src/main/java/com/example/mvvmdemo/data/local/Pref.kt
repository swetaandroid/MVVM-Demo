package com.example.mvvmdemo.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.mvvmdemo.MVVMDemoApp

object Pref {

    private var sharedPreferences: SharedPreferences? = null

    const val PREF_FILE: String = "MVVM_DEMO_PREF"
    private fun openPreference() {
        sharedPreferences =
            MVVMDemoApp.instance.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE)
    }

    fun getStringValue(key: String, defaultValue: String): String {
        openPreference()
        val result = sharedPreferences!!.getString(key, defaultValue).toString()
        sharedPreferences = null
        return result
    }

    fun setStringValue(key: String, value: String) {
        openPreference()
        sharedPreferences!!.edit {
            this.putString(key, value)
        }
        sharedPreferences = null
    }

    fun setIntValue(key: String, value: Int) {
        openPreference()
        sharedPreferences!!.edit {
            this.putInt(key, value)
        }
        sharedPreferences = null
    }

    fun getIntValue(key: String, defaultValue: Int): Int {
        openPreference()
        val result = sharedPreferences!!.getInt(key, defaultValue)
        sharedPreferences = null
        return result
    }

    fun setFloatValue(key: String, value: Float) {
        openPreference()
        sharedPreferences!!.edit {
            this.putFloat(key, value)
        }
        sharedPreferences = null
    }

    fun getFloatValue(key: String, defaultValue: Float): Float {
        openPreference()
        val result = sharedPreferences!!.getFloat(key, defaultValue)
        sharedPreferences = null
        return result
    }

    fun getBooleanValue(key: String, defaultValue: Boolean): Boolean {
        openPreference()
        val result = sharedPreferences!!.getBoolean(key, defaultValue)
        sharedPreferences = null
        return result
    }

    fun setBooleanValue(key: String, value: Boolean) {
        openPreference()
        sharedPreferences!!.edit {
            this.putBoolean(key, value)
        }
        sharedPreferences = null
    }

    private fun remove(key: String) {
        openPreference()
        sharedPreferences!!.edit {
            this.remove(key)
        }
        sharedPreferences = null
    }

    fun clearAllPref() {
        remove(PREF_LANGUAGE_CODE)
        remove(PREF_CUSTOMER_NAME)
    }

    const val PREF_LANGUAGE_CODE: String = "PREF_LANGUAGE_CODE"
    const val PREF_CUSTOMER_NAME: String = "PREF_CUSTOMER_NAME"
}