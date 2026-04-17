package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext

class Screen2AComponent(
    componentContext: ComponentContext,
    private val navigateToScreen2B: () -> Unit
) : ComponentContext by componentContext {
    val onBack: () -> Unit = {}
    fun onNavigateToScreen2B(): Unit = navigateToScreen2B()
}
