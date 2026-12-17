package com.example.solutions.feature.auth.presentation.di

import com.example.solutions.feature.auth.presentation.screen.viewmodel.AuthViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val authPresentationModule = module {
    viewModelOf(::AuthViewModel)
}
