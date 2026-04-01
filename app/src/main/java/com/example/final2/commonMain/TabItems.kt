package com.example.final2.commonMain

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions
import cafe.adriel.voyager.transitions.SlideTransition

sealed class MainTab : Tab {
    abstract val icon: ImageVector
    abstract val title: String
    abstract val initialScreen: Screen

    override val options: TabOptions
        @Composable
        get() {
            return TabOptions(
                index = when (this) {
                    is Tab1 -> 0u
                    is Tab2 -> 1u
                    is Tab3 -> 2u
                },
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
    override val title = "Tab 1"
    override val initialScreen: Screen = Screen1A()
}

class Tab2 : MainTab() {
    override val icon = Icons.Default.Search
    override val title = "Tab 2"
    override val initialScreen: Screen = Screen2A()
}

class Tab3 : MainTab() {
    override val icon = Icons.Default.Settings
    override val title = "Tab 3"
    override val initialScreen: Screen = Screen3A()
}

@Composable
fun BottomNavigationBar(
    onTabSelected: (Int) -> Unit,
    selectedTabIndex: Int
) {
    val tabs = listOf(Tab1(), Tab2(), Tab3())
    NavigationBar {
        tabs.forEachIndexed { index, tab ->
            NavigationBarItem(
                selected = selectedTabIndex == index,
                onClick = { onTabSelected(index) },
                icon = {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.title
                    )
                },
                label = {
                    Text(tab.title)
                }
            )
        }
    }
}
