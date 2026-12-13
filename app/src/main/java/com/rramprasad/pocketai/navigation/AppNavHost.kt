package com.rramprasad.pocketai.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.rramprasad.feature.chat.navigation.ChatRoute
import com.rramprasad.feature.chat.navigation.chatSection
import com.rramprasad.feature.history.navigation.historySection
import com.rramprasad.feature.login.navigation.ForgotPasswordRoute
import com.rramprasad.feature.login.navigation.LoginRoute
import com.rramprasad.feature.login.navigation.RegisterRoute
import com.rramprasad.feature.login.navigation.loginSection
import com.rramprasad.feature.settings.navigation.settingsSection
import com.rramprasad.feature.tools.navigation.toolsSection

@Composable
fun AppNavHost(
    navigationState: NavigationState,
    navigator: Navigator,
    onLogout: () -> Unit = {}
) {
    val entryProvider = entryProvider<NavKey> {
        loginSection(
            onNavigateToRegister = { navigator.navigate(RegisterRoute) },
            onNavigateToForgotPassword = { navigator.navigate(ForgotPasswordRoute) },
            onNavigateToLogin = { navigator.navigate(LoginRoute) },
            onLoginSuccess = { navigator.navigate(ChatRoute) }
        )
        chatSection()
        historySection()
        settingsSection(onLogout = onLogout)
        toolsSection()
    }

    NavDisplay(
        entries = navigationState.toEntries(entryProvider),
        onBack = { navigator.goBack() }
    )
}
