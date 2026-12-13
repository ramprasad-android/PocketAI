package com.rramprasad.feature.settings.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.rramprasad.feature.settings.ui.SettingsScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<NavKey>.settingsSection(
    onLogout: () -> Unit = {}
) {
    entry<SettingsRoute> {
        SettingsScreen(onLogout = onLogout)
    }
}

@Serializable
data object SettingsRoute : NavKey
