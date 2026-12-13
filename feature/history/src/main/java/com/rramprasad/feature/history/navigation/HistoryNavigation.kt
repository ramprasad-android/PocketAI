package com.rramprasad.feature.history.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.rramprasad.feature.history.ui.HistoryScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<NavKey>.historySection() {
    entry<HistoryRoute> {
        HistoryScreen()
    }
}

@Serializable
data object HistoryRoute : NavKey
