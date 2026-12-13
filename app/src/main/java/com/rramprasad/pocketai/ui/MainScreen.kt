package com.rramprasad.pocketai.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.rramprasad.feature.chat.navigation.ChatRoute
import com.rramprasad.feature.history.navigation.HistoryRoute
import com.rramprasad.feature.settings.navigation.SettingsRoute
import com.rramprasad.feature.tools.navigation.ToolsRoute
import com.rramprasad.pocketai.navigation.AppBottomNavigationBar
import com.rramprasad.pocketai.navigation.AppNavHost
import com.rramprasad.pocketai.navigation.Navigator
import com.rramprasad.pocketai.navigation.rememberNavigationState

@Composable
fun MainScreen(onLogout: () -> Unit = {}) {
    val topLevelRoutes = remember {
        setOf(ChatRoute, HistoryRoute, SettingsRoute, ToolsRoute)
    }

    val navigationState = rememberNavigationState(
        startRoute = ChatRoute,
        topLevelRoutes = topLevelRoutes
    )

    val navigator = remember(navigationState) {
        Navigator(navigationState)
    }

    Scaffold(
        bottomBar = {
            AppBottomNavigationBar(
                navigationState = navigationState,
                navigator = navigator
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            AppNavHost(
                navigationState = navigationState,
                navigator = navigator,
                onLogout = onLogout
            )
        }
    }
}
