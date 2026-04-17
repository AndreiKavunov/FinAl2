package com.example.final2.feature.home.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.essenty.instancekeeper.getOrCreate
import com.example.final2.core.data.repository.FaceRepository
import kotlinx.coroutines.flow.StateFlow

interface HomeComponent {
    val count: StateFlow<Int>
    val isLoading: StateFlow<Boolean>
    fun increment()
    fun decrement()
    fun onNavigateToDetails()
    val onBack: () -> Unit
}

class DefaultHomeComponent(
    componentContext: ComponentContext,
    private val onNavigateToDetails: (Int) -> Unit,
    repository: FaceRepository
) : HomeComponent, ComponentContext by componentContext {

    private val screenModel: HomeScreenModel = instanceKeeper.getOrCreate {
        HomeScreenModel(repository)
    }

    override val count: StateFlow<Int> = screenModel.count
    override val isLoading: StateFlow<Boolean> = screenModel.isLoading

    override fun increment() = screenModel.increment()
    override fun decrement() = screenModel.decrement()
    override fun onNavigateToDetails() = onNavigateToDetails(count.value)
    override val onBack: () -> Unit = {}
}
