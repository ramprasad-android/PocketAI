package com.rramprasad.feature.chat.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.rramprasad.feature.chat.ui.ChatScreen
import kotlinx.serialization.Serializable

fun NavGraphBuilder.chatNavGraph(
    navController: NavHostController,
) {
    navigation<ChatGraph>(startDestination = ChatRoute) {
        composable<ChatRoute> {
            ChatScreen()
        }
    }
}

@Serializable
data object ChatGraph

@Serializable
data object ChatRoute
