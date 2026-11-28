package com.rramprasad.history.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.rramprasad.history.ui.HistoryScreen
import kotlinx.serialization.Serializable

fun NavGraphBuilder.historyNavGraph(
    navController: NavHostController,
) {
    navigation<HistoryGraph>(startDestination = HistoryRoute) {
        composable<HistoryRoute> {
            HistoryScreen()
        }
    }
}

@Serializable
data object HistoryGraph

@Serializable
data object HistoryRoute