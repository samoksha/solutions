package com.example.solutions.feature.auth.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.solutions.feature.auth.presentation.screen.viewmodel.AuthIntent
import com.example.solutions.feature.auth.presentation.screen.viewmodel.AuthState
import com.example.solutions.feature.auth.presentation.screen.viewmodel.AuthViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AuthScreen(
    viewModel: AuthViewModel = koinViewModel(),
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    AuthScreenContent(
        state = state,
        handleIntent = { intent -> viewModel.handleIntent(intent) },
    )
}

@Composable
fun AuthScreenContent(
    state: AuthState,
    handleIntent: (AuthIntent) -> Unit = {},
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = { /** todo */ },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.spacedBy(
                space = 16.dp,
                alignment = Alignment.CenterVertically,
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Auth Screen")
            Button(
                onClick = { handleIntent(AuthIntent.Authenticate) }
            ) {
                Text("Authenticate")
            }
            Button(
                onClick = { handleIntent(AuthIntent.NavigateBack) }
            ) {
                Text("Back")
            }
        }
    }
}
