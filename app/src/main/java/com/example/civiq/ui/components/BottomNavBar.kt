package com.example.civiq.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.civiq.ui.navigation.Screen

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    val items = listOf(
        Triple(Screen.Home, "Home", Icons.Filled.Home),
        Triple(Screen.Discover, "Discover", Icons.Filled.Explore), // Compass equivalent
        Triple(Screen.Services, "Services", Icons.Filled.GridView), // Grid3x3 equivalent
        Triple(Screen.Chat, "Chat", Icons.Filled.Chat),
        Triple(Screen.Profile, "Profile", Icons.Filled.Person)
    )

    NavigationBar(
        containerColor = Color.White,
        contentColor = Color(0xFF1E3A8A), // Blue 900
        tonalElevation = 8.dp
    ) {
        items.forEach { (screen, label, icon) ->
            val isSelected = currentRoute == screen.route

            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        modifier = Modifier.size(24.dp),
                        tint = if (isSelected) Color(0xFF1E3A8A) else Color.Gray
                    )
                },
                label = { Text(label) },
                selected = isSelected,
                onClick = {
                    if (!isSelected) {
                        navController.navigate(screen.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xFFDBEAFE) // Blue 100
                )
            )
        }
    }
}