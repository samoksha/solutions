package com.example.solutions

import android.app.Application
import com.example.solutions.di.initKoin
import com.example.solutions.logger.initNapierLogger
import org.koin.android.ext.koin.androidContext

class SolutionsApp : Application() {
    override fun onCreate() {
        super.onCreate()

        initKoin {
            androidContext(this@SolutionsApp)
        }

        initNapierLogger()
    }
}
