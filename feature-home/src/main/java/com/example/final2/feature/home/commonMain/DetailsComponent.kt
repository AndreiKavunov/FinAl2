package com.example.final2.feature.home.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.getOrCreate
import kotlinx.coroutines.flow.StateFlow

interface DetailsComponent {
    val itemId: Int
    val data: StateFlow<String>
    val onBack: () -> Unit
}

class DefaultDetailsComponent(
    componentContext: ComponentContext,
    override val itemId: Int,
    override val onBack: () -> Unit
) : DetailsComponent, ComponentContext by componentContext {

    private val screenModel: DetailsScreenModel = instanceKeeper.getOrCreate {
        DetailsScreenModel(itemId)
    }

    override val data: StateFlow<String> = screenModel.data
}
