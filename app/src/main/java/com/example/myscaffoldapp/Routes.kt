package com.example.myscaffoldapp

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

@Serializable
sealed class Destination(val label: String) {
    @Serializable
    data object Home : Destination("Home")
    @Serializable
    data object MySports : Destination("My Sports")
    @Serializable
    data object Settings : Destination("Settings")
    
    // Secondary destinations
    @Serializable
    data class SportDetail(val name: String) : Destination(name)
}

sealed class BottomNavigation(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: Destination
) {
    data object Home : BottomNavigation(
        "Home", Icons.Filled.Home, Icons.Outlined.Home, Destination.Home
    )
    data object MySports : BottomNavigation(
        "My Sports", Icons.Filled.Person, Icons.Outlined.Person, Destination.MySports
    )
    data object Settings : BottomNavigation(
        "Settings", Icons.Filled.Settings, Icons.Outlined.Settings, Destination.Settings
    )
}
