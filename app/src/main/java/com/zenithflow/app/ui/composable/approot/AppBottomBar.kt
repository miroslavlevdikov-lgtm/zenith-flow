package com.zenithflow.app.ui.composable.approot

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import com.zenithflow.app.ui.composable.navigation.NavRoute
import com.zenithflow.app.ui.theme.ZenithEmerald
import com.zenithflow.app.ui.theme.ZenithNavy

data class BottomNavItem(
    @field:StringRes val titleRes: Int,
    val icon: ImageVector,
    val route: NavRoute,
)

@Composable
fun AppBottomBar(
    currentDestination: NavDestination?,
    navigationItems: List<BottomNavItem>,
    onNavigateToRoute: (BottomNavItem) -> Unit,
) {
    NavigationBar(
        containerColor = ZenithNavy,
        contentColor = ZenithEmerald,
    ) {
        navigationItems.forEach { item ->
            val selected = isSelectedDestination(currentDestination, item.route)
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigateToRoute(item) },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = stringResource(item.titleRes),
                        modifier = Modifier.size(if (selected) 28.dp else 24.dp)
                    )
                },
                label = {
                    Text(
                        text = stringResource(item.titleRes),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                        )
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = ZenithEmerald,
                    selectedTextColor = ZenithEmerald,
                    indicatorColor = ZenithEmerald.copy(alpha = 0.15f),
                    unselectedIconColor = Color.White.copy(alpha = 0.45f),
                    unselectedTextColor = Color.White.copy(alpha = 0.45f),
                ),
            )
        }
    }
}

private fun isSelectedDestination(destination: NavDestination?, route: NavRoute): Boolean {
    return destination?.let {
        destination.hierarchy.any { navDestination -> navDestination.hasRoute(route::class) }
    } ?: return false
}
