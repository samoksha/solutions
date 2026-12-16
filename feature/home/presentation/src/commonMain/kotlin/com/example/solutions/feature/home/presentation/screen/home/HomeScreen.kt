package com.example.solutions.feature.home.presentation.screen.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.compose.viewmodel.koinViewModel
import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeViewModel
import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeState
import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeIntent

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    HomeScreenContent(
        state = state,
        handleIntent = { intent -> viewModel.handleIntent(intent) },
    )
}

@Composable
fun HomeScreenContent(
    state: HomeState,
    handleIntent: (HomeIntent) -> Unit = {},
) {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { /** todo */ },
    ) { innerPadding ->
        /** todo */
    }
}
