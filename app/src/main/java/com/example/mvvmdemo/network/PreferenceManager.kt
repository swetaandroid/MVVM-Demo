package com.example.mvvmdemo.network

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.example.mvvmdemo.MVVMDemoApp
import org.json.JSONArray

object Pref {

    private var sharedPreferences: SharedPreferences? = null

    const val PREF_FILE: String = "MVVM_DEMO_PREF"
    private fun openPreference() {

        sharedPreferences =
            MVVMDemoApp.instance.getSharedPreferences(PREF_FILE, Context.MODE_PRIVATE)

    }

    /*Fore String Value Store*/
    fun getStringValue(key: String, defaultValue: String): String {
        openPreference()
        val result = sharedPreferences!!.getString(key, defaultValue).toString()
        sharedPreferences = null
        return result
    }

    /*fun setStringValue(key: String, value: String) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putString(key, value)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }*/

    fun setStringValue(key: String, value: String) {
        openPreference()
        sharedPreferences!!.edit {
            this.putString(key, value)
        }
        sharedPreferences = null
    }


    /*For Integer Value*/
    fun setIntValue(key: String, value: Int) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putInt(key, value)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }

    fun getIntValue(key: String, defaultValue: Int): Int {
        openPreference()
        val result = sharedPreferences!!.getInt(key, defaultValue)
        sharedPreferences = null
        return result
    }

    /*For Float Value*/
    fun setFloatValue(key: String, value: Float) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putFloat(key, value)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }

    fun getFloatValue(key: String, defaultValue: Float): Float {
        openPreference()
        val result = sharedPreferences!!.getFloat(key, defaultValue)
        sharedPreferences = null
        return result
    }


    /*For boolean Value Store*/
    fun getBooleanValue(key: String, defaultValue: Boolean): Boolean {
        openPreference()
        val result = sharedPreferences!!.getBoolean(key, defaultValue)
        sharedPreferences = null
        return result
    }

    fun setBooleanValue(key: String, value: Boolean) {
        openPreference()
        val prefsPrivateEditor: SharedPreferences.Editor? = sharedPreferences!!.edit()
        prefsPrivateEditor!!.putBoolean(key, value)
        prefsPrivateEditor.apply()
    }

    /*For Remove variable from pref*/
    private fun remove(key: String) {
        openPreference()
        val prefsPrivateEditor = sharedPreferences!!.edit()
        prefsPrivateEditor.remove(key)
        prefsPrivateEditor.apply()
        sharedPreferences = null
    }

    /*For Remove variable from pref*/
    fun clearAllPref() {
        remove(PREF_LANGUAGE_CODE)
        remove(PREF_CUSTOMER_NAME)
    }

    const val PREF_LANGUAGE_CODE: String = "PREF_LANGUAGE_CODE"
    const val PREF_CUSTOMER_NAME: String = "PREF_CUSTOMER_NAME"

}