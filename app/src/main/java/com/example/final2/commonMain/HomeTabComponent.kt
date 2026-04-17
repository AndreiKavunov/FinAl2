package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import com.example.final2.core.data.repository.FaceRepository
import com.example.final2.core.data.repository.FaceRepositoryImpl
import com.example.final2.feature.home.commonMain.DefaultHomeComponent
import com.example.final2.feature.home.commonMain.DefaultDetailsComponent
import kotlinx.serialization.Serializable

class HomeTabComponent(
    componentContext: ComponentContext
) : TabComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()
    private val repository: FaceRepository = FaceRepositoryImpl()

    override val childStack: Value<ChildStack<*, TabChild>> = childStack(
        source = navigation,
        serializer = Config.serializer(),
        initialConfiguration = Config.Home,
        handleBackButton = true,
        childFactory = ::createChild
    )

    override val title = "Home"

    private fun createChild(config: Config, componentContext: ComponentContext): TabChild {
        return when (config) {
            is Config.Home -> TabChild.Screen(DefaultHomeComponent(componentContext, onNavigateToDetails = { itemId ->
                navigation.push(Config.Details(itemId))
            }, repository = repository))
            is Config.Details -> TabChild.Screen(DefaultDetailsComponent(componentContext, config.itemId, onBack = {
                navigation.pop()
            }))
        }
    }

    @Serializable
    sealed class Config {
        @Serializable
        data object Home : Config()

        @Serializable
        data class Details(val itemId: Int) : Config()
    }
}
