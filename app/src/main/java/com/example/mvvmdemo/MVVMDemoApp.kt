package com.example.mvvmdemo

import android.app.Application

class MVVMDemoApp : Application() {
    
    companion object {
        lateinit var instance: MVVMDemoApp

//        lateinit var preferenceManager: PreferenceManager
//            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this

//        preferenceManager = PreferenceManager(this)
    }
}
