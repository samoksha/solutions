package com.example.solutions.feature.home.presentation.screen.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeIntent
import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeState
import com.example.solutions.feature.home.presentation.screen.home.viewmodel.HomeViewModel
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import solutions.feature.home.presentation.generated.resources.Res
import solutions.feature.home.presentation.generated.resources.compose_multiplatform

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
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .padding(innerPadding)
                //.safeContentPadding()
                .background(MaterialTheme.colorScheme.tertiaryContainer)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greeting")
                }
            }
        }
    }
}
