package com.example.solutions.di

import com.example.solutions.core.toast.ToastManager
import com.example.solutions.core.toast.ToastManagerImplAndroid
import com.example.solutions.navigation.AndroidAppExitHandler
import com.example.solutions.navigation.router.AppExitHandler
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformModule: Module
    get() = module {
        singleOf(::ToastManagerImplAndroid) bind ToastManager::class
        single<AppExitHandler>(createdAtStart = true) {
            AndroidAppExitHandler(application = androidApplication())
        }
    }
