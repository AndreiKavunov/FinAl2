package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable

class SettingsTabComponent(
    componentContext: ComponentContext
) : TabComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()

    override val childStack: Value<ChildStack<*, TabChild>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Screen3A,
        handleBackButton = true,
        childFactory = ::createChild
    )

    override val title = "Settings"

    private fun createChild(config: Config, componentContext: ComponentContext): TabChild {
        return when (config) {
            is Config.Screen3A -> TabChild.Screen(Screen3AComponent(componentContext, navigateToScreen3B = {
                navigation.push(Config.Screen3B)
            }))
            is Config.Screen3B -> TabChild.Screen(Screen3BComponent(componentContext, onBack = {
                navigation.pop()
            }))
        }
    }

    @Serializable
    sealed class Config {
        @Serializable
        data object Screen3A : Config()

        @Serializable
        data object Screen3B : Config()
    }
}
