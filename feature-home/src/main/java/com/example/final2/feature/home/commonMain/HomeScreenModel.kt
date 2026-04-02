package com.example.final2.feature.home.commonMain

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import com.example.final2.core.data.repository.FaceRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeScreenModel(
    private val repository: FaceRepository
) : ScreenModel {

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadInitialCount()
    }

    private fun loadInitialCount() {
        screenModelScope.launch {
            _isLoading.value = true
            val initialCount = repository.getCount()
            _count.value = initialCount
            _isLoading.value = false
        }
    }

    fun increment() {
        screenModelScope.launch {
            _isLoading.value = true
            val newCount = repository.incrementCount()
            _count.value = newCount
            _isLoading.value = false
        }
    }

    fun decrement() {
        screenModelScope.launch {
            _isLoading.value = true
            val newCount = repository.decrementCount()
            _count.value = newCount
            _isLoading.value = false
        }
    }

    override fun onDispose() {
        super.onDispose()
        println("HomeScreenModel disposed")
    }
}
