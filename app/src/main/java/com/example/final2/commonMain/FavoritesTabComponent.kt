package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable

class FavoritesTabComponent(
    componentContext: ComponentContext
) : TabComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, TabChild>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Screen2A,
        handleBackButton = true,
        childFactory = ::createChild
    )

    override val title = "Favorites"

    private fun createChild(config: Config, componentContext: ComponentContext): TabChild {
        return when (config) {
            is Config.Screen2A -> TabChild.Screen(Screen2AComponent(componentContext, navigateToScreen2B = {
                navigation.push(Config.Screen2B)
            }))
            is Config.Screen2B -> TabChild.Screen(Screen2BComponent(componentContext, onBack = {
                navigation.pop()
            }))
        }
    }

    @Serializable
    sealed class Config {
        @Serializable
        data object Screen2A : Config()

        @Serializable
        data object Screen2B : Config()
    }
}
