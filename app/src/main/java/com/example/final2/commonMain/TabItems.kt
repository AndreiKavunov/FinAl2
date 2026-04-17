package com.example.final2.commonMain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class TabType(val icon: ImageVector, val title: String) {
    data object Home : TabType(Icons.Default.Home, "Home")
    data object Favorites : TabType(Icons.Default.Star, "Favorites")
    data object Settings : TabType(Icons.Default.Settings, "Settings")
}
