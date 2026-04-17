package com.example.final2.commonMain

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.router.stack.pop
import com.arkivanov.decompose.router.stack.push
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable

interface TabComponent {
    val childStack: Value<ChildStack<*, TabChild>>
    val title: String
}

sealed class TabChild {
    data class Screen(val component: Any) : TabChild()
}
