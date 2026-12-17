package com.example.solutions.feature.home.presentation.di

import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homePresentationModule = module {

    //single<CoroutineScope> { AppCoroutineScope() } // Alive during whole app lifecycle

    //singleOf(::MainRouterImpl) bind MainRouter::class

    // region Usecase
    //factoryOf(::CreateTransactionUseCaseImpl).bind<CreateTransactionUseCase>()
    // endregion

    // region Viewmodel
    viewModelOf(::HomeViewModel)
    // endregion
}
