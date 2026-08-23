package com.example.mvvmdemo

import android.app.Application
import com.example.mvvmdemo.network.Pref


class MVVMDemoApp : Application() {

    override fun onCreate() {
        super.onCreate()
        instance = this

        Pref.init(this)
    }

    companion object {
        lateinit var instance: MVVMDemoApp
            private set
    }
}
