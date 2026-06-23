package com.example.kmptest

import android.app.Application
import com.example.kmptest.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class KMPtestApp: Application(){
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@KMPtestApp)
        }
    }
}