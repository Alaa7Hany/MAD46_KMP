package com.example.kmptest

import android.app.Application
import com.example.kmptest.data.database.appContext
import com.example.kmptest.di.initKoin
import org.koin.android.ext.koin.androidContext

class KMPtestApp: Application(){

    override fun onCreate() {
        super.onCreate()
        appContext = this
        initKoin {
            androidContext(this@KMPtestApp)
        }
    }
}