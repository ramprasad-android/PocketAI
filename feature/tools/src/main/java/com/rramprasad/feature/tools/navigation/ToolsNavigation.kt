package com.rramprasad.feature.tools.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.rramprasad.feature.tools.ui.ToolsScreen
import kotlinx.serialization.Serializable

fun NavGraphBuilder.toolsNavGraph(
    navController: NavHostController,
) {
    navigation<ToolsGraph>(startDestination = ToolsRoute) {
        composable<ToolsRoute> {
            ToolsScreen()
        }
    }
}

@Serializable
data object ToolsGraph

@Serializable
data object ToolsRoute