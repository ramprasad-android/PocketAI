package com.rramprasad.feature.history.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@Composable
fun HistoryScreen() {
    Scaffold(
        modifier = androidx.compose.ui.Modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text("History")
                }
            )
        },
    ) { paddingValues ->
        Box(modifier = androidx.compose.ui.Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            Text(text = "History Screen")
        }
    }
}