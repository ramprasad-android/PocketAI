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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import com.rramprasad.feature.chat.navigation.ChatRoute
import com.rramprasad.feature.history.navigation.HistoryRoute
import com.rramprasad.feature.settings.navigation.SettingsRoute
import com.rramprasad.feature.tools.navigation.ToolsRoute

@Composable
fun AppBottomNavigationBar(
    navigationState: NavigationState,
    navigator: Navigator
) {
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

    NavigationBar {
        items.forEach { item ->
            val selected = item.route == navigationState.topLevelRoute
            NavigationBarItem(
                selected = selected,
                onClick = {
                    navigator.navigate(item.route)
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

data class BottomNavItem(
    val title: String,
    val route: NavKey,
    val icon: ImageVector
)
