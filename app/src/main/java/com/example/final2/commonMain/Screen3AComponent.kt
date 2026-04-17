package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext

class Screen3AComponent(
    componentContext: ComponentContext,
    private val navigateToScreen3B: () -> Unit
) : ComponentContext by componentContext {
    val onBack: () -> Unit = {}
    fun onNavigateToScreen3B(): Unit = navigateToScreen3B()
}
