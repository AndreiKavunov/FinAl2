package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable

interface RootComponent {
    val childStack: Value<ChildStack<*, RootChild>>
    fun selectTab(index: Int)
}

class DefaultRootComponent(
    componentContext: ComponentContext
) : RootComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()
    private var currentTabIndex: Int = 0

    override val childStack: Value<ChildStack<*, RootChild>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Tab1,
        handleBackButton = true,
        childFactory = ::createChild
    )

    private fun createChild(config: Config, componentContext: ComponentContext): RootChild {
        return when (config) {
            is Config.Tab1 -> RootChild.Tab1(HomeTabComponent(componentContext))
            is Config.Tab2 -> RootChild.Tab2(FavoritesTabComponent(componentContext))
            is Config.Tab3 -> RootChild.Tab3(SettingsTabComponent(componentContext))
        }
    }

    override fun selectTab(index: Int) {
        if (index == currentTabIndex) return
        currentTabIndex = index
        val targetConfig = when (index) {
            0 -> Config.Tab1
            1 -> Config.Tab2
            else -> Config.Tab3
        }
        navigation.bringToFront(targetConfig)
    }

    @Serializable
    sealed class Config {
        @Serializable
        data object Tab1 : Config()

        @Serializable
        data object Tab2 : Config()

        @Serializable
        data object Tab3 : Config()
    }
}

sealed class RootChild {
    data class Tab1(val component: HomeTabComponent) : RootChild()
    data class Tab2(val component: FavoritesTabComponent) : RootChild()
    data class Tab3(val component: SettingsTabComponent) : RootChild()
}
