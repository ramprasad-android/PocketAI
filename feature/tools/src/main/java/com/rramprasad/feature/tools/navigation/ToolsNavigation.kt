package com.rramprasad.feature.tools.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.rramprasad.feature.tools.ui.ToolsScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<NavKey>.toolsSection() {
    entry<ToolsRoute> {
        ToolsScreen()
    }
}

@Serializable
data object ToolsRoute : NavKey
