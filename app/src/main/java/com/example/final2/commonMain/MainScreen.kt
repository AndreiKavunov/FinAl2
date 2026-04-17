package com.example.final2.commonMain

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.draw.alpha
import com.arkivanov.decompose.Child
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState

@Composable
fun AppRoot(component: RootComponent) {
    val childStack by component.childStack.subscribeAsState()
    val activeChildIndex = when (childStack.active.instance) {
        is RootChild.Tab1 -> 0
        is RootChild.Tab2 -> 1
        is RootChild.Tab3 -> 2
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = activeChildIndex == index,
                        onClick = { component.selectTab(index) },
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
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Children(stack = childStack) { child ->
                when (val instance = child.instance) {
                    is RootChild.Tab1 -> TabContent(instance.component)
                    is RootChild.Tab2 -> TabContent(instance.component)
                    is RootChild.Tab3 -> TabContent(instance.component)
                }
            }
        }
    }
}

@Composable
fun TabContent(component: TabComponent) {
    val childStack by component.childStack.subscribeAsState()
    Children(stack = childStack, animation = stackAnimation(fade())) { child ->
        when (val instance = child.instance) {
            is TabChild.Screen -> ScreenContent(instance.component)
        }
    }
}


@Composable
fun ScreenContent(component: Any) {
    when (component) {
        is com.example.final2.feature.home.commonMain.HomeComponent -> com.example.final2.feature.home.commonMain.HomeContent(component)
        is com.example.final2.feature.home.commonMain.DetailsComponent -> com.example.final2.feature.home.commonMain.DetailsContent(component)
        is Screen2AComponent -> Screen2AContent(component)
        is Screen2BComponent -> Screen2BContent(component)
        is Screen3AComponent -> Screen3AContent(component)
        is Screen3BComponent -> Screen3BContent(component)
    }
}

data class TabItem(
    val icon: ImageVector,
    val title: String
)

private val tabs = listOf(
    TabItem(Icons.Default.Home, "Home"),
    TabItem(Icons.Default.Star, "Favorites"),
    TabItem(Icons.Default.Settings, "Settings")
)

