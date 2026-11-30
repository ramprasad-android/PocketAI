package com.rramprasad.pocketai.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.rramprasad.feature.chat.navigation.ChatRoute
import com.rramprasad.feature.history.navigation.HistoryRoute
import com.rramprasad.feature.settings.navigation.SettingsRoute
import com.rramprasad.feature.tools.navigation.ToolsRoute

@Composable
fun AppBottomNavigationBar(navController: NavHostController) {

    val items = listOf(
        BottomNavItem(
            title = "Chat",
            route = ChatRoute,
            icon = Icons.Default.Face
        ),
        BottomNavItem(
            title = "History",
            route = HistoryRoute,
            icon = Icons.Default.DateRange
        ),
        BottomNavItem(
            title = "Settings",
            route = SettingsRoute,
            icon = Icons.Default.Settings
        ),
        BottomNavItem(
            title = "Tools",
            route = ToolsRoute,
            icon = Icons.Default.Star
        )
    )

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    NavigationBar {
        items.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.hasRoute(item.route::class) } == true
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(item.icon, contentDescription = item.title)
                },
                label = {
                    Text(item.title)
                }
            )
        }

    }
}

data class BottomNavItem<T : Any>(
    val title: String,
    val route: T,
    val icon: ImageVector,
)