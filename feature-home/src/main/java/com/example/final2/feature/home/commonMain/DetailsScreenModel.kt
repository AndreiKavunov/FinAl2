package com.example.final2.feature.home.commonMain

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class DetailsScreenModel(private val itemId: Int) : ScreenModel {
    private val _data = MutableStateFlow("Loading...")
    val data: StateFlow<String> = _data.asStateFlow()

    init {
        screenModelScope.launch {
            delay(1000)
            _data.value = "Loaded data for item $itemId"
        }
    }
}
