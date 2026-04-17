package com.example.final2.feature.home.commonMain

import com.arkivanov.essenty.instancekeeper.InstanceKeeper
import com.example.final2.core.data.repository.FaceRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeScreenModel(
    private val repository: FaceRepository
) : InstanceKeeper.Instance {

    private val scope = CoroutineScope(SupervisorJob())

    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadInitialCount()
    }

    private fun loadInitialCount() {
        scope.launch {
            _isLoading.value = true
            val initialCount = repository.getCount()
            _count.value = initialCount
            _isLoading.value = false
        }
    }

    fun increment() {
        scope.launch {
            _isLoading.value = true
            val newCount = repository.incrementCount()
            _count.value = newCount
            _isLoading.value = false
        }
    }

    fun decrement() {
        scope.launch {
            _isLoading.value = true
            val newCount = repository.decrementCount()
            _count.value = newCount
            _isLoading.value = false
        }
    }

    override fun onDestroy() {}
}
