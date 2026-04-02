package com.example.final2.commonMain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.vector.ImageVector
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import cafe.adriel.voyager.transitions.SlideTransition
import com.example.final2.feature.home.commonMain.HomeScreen


// MainTab.kt
abstract class MainTab : Tab {
    abstract val icon: ImageVector
    abstract val title: String
    abstract val initialScreen: Screen
    abstract val tabIndex: UShort

    override val options: TabOptions
        @Composable
        get() = remember {
            TabOptions(
                index = tabIndex,
                title = title
            )
        }

    @Composable
    override fun Content() {
        Navigator(screen = initialScreen) { navigator ->
            SlideTransition(navigator = navigator)
        }
    }
}

class Tab1 : MainTab() {
    override val icon = Icons.Default.Home
    override val title = "Home"
    override val initialScreen: Screen = HomeScreen()
    override val tabIndex: UShort = 0u
}

class Tab2 : MainTab() {
    override val icon = Icons.Default.Star
    override val title = "Favorites"
    override val initialScreen: Screen = Screen2A()
    override val tabIndex: UShort = 1u
}

class Tab3 : MainTab() {
    override val icon = Icons.Default.Settings
    override val title = "Settings"
    override val initialScreen: Screen = Screen3A()
    override val tabIndex: UShort = 2u
}