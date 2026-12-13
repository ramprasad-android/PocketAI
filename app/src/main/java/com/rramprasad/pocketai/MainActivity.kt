package com.rramprasad.pocketai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rramprasad.pocketai.ui.AuthState
import com.rramprasad.pocketai.ui.AuthScreen
import com.rramprasad.pocketai.ui.MainScreen
import com.rramprasad.pocketai.ui.MainViewModel
import com.rramprasad.pocketai.ui.theme.PocketAITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PocketAITheme {
                val viewModel: MainViewModel = viewModel()
                val authState by viewModel.authState.collectAsStateWithLifecycle()

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    when (authState) {
                        is AuthState.Loading -> {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                        is AuthState.LoggedOut -> {
                            AuthScreen()
                        }
                        is AuthState.LoggedIn -> {
                            MainScreen(onLogout = { viewModel.logout() })
                        }
                    }
                }
            }
        }
    }
}
