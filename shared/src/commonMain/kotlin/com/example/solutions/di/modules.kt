package com.example.solutions.di

import com.example.solutions.core.navigation.router.Router
import com.example.solutions.feature.auth.presentation.di.authPresentationModule
import com.example.solutions.feature.home.presentation.di.homePresentationModule
import com.example.solutions.navigation.router.RouterImpl
import org.koin.core.module.Module
import org.koin.dsl.module

expect val platformModule: Module

private val navigationModule = module {
    single<Router> { RouterImpl(exitHandler = get()) }
}

internal val sharedModule: List<Module> =
    authPresentationModule +
            homePresentationModule +
            navigationModule
