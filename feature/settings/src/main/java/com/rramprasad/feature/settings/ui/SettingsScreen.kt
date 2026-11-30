package com.rramprasad.feature.settings.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@Composable
fun SettingsScreen() {
    Scaffold(
        modifier = androidx.compose.ui.Modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text("Settings")
                }
            )
        },
    ) { paddingValues ->
        Box(modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            Text(text = "Settings Screen")
        }
    }
}