package com.rramprasad.feature.chat.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.rramprasad.feature.chat.ui.ChatScreen
import kotlinx.serialization.Serializable

fun EntryProviderScope<NavKey>.chatSection() {
    entry<ChatRoute> {
        ChatScreen()
    }
}

@Serializable
data object ChatRoute : NavKey
