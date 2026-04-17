package com.example.final2.feature.home.commonMain

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetailsScreenModel(private val itemId: Int) : InstanceKeeper.Instance {
    private val scope = CoroutineScope(SupervisorJob())
    private val _data = MutableStateFlow("Loading...")
    val data: StateFlow<String> = _data.asStateFlow()

    init {
        scope.launch {
            delay(1000)
            _data.value = "Loaded data for item $itemId"
        }
    }

    override fun onDestroy() {}
}
