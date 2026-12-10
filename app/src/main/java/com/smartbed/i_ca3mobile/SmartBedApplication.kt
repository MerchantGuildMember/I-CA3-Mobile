package com.smartbed.i_ca3mobile

import android.app.Application
import com.smartbed.data.AppContainer

class SmartBedApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}