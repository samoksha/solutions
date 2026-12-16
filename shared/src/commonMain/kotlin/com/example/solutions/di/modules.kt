package com.example.solutions.di

import com.example.solutions.feature.home.presentation.di.HomePresentationModule
import org.koin.core.module.Module

expect val platformModule: Module

internal val sharedModule = HomePresentationModule
