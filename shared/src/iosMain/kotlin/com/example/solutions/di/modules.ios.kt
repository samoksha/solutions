package com.example.solutions.di

import com.example.solutions.core.toast.ToastManager
import com.example.solutions.core.toast.ToastManagerImplIos
import com.example.solutions.navigation.IosAppExitHandler
import com.example.solutions.navigation.router.AppExitHandler
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformModule: Module
    get() = module {
        singleOf(::ToastManagerImplIos) bind ToastManager::class
        singleOf(::IosAppExitHandler) bind AppExitHandler::class
    }
