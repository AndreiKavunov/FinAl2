package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext

class Screen2BComponent(
    componentContext: ComponentContext,
    val onBack: () -> Unit
) : ComponentContext by componentContext
