package com.rramprasad.pocketai.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.rramprasad.feature.chat.navigation.ChatGraph
import com.rramprasad.feature.chat.navigation.chatNavGraph
import com.rramprasad.feature.history.navigation.historyNavGraph
import com.rramprasad.feature.settings.navigation.settingsNavGraph
import com.rramprasad.feature.tools.navigation.toolsNavGraph
import kotlinx.serialization.Serializable

@Composable
fun AppNavHost(navController: NavHostController) {
        NavHost(navController = navController, startDestination = ChatGraph) {
                chatNavGraph(navController)
                historyNavGraph(navController)
                settingsNavGraph(navController)
                toolsNavGraph(navController)
        }
}