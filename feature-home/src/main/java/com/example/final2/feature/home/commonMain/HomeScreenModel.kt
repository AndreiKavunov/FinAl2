package com.example.final2.feature.home.commonMain

import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.screenModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeScreenModel : ScreenModel {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun increment() {
        // screenModelScope привязан к жизненному циклу Screen
        screenModelScope.launch {
            _isLoading.value = true
            // Имитация асинхронной операции
            delay(500)
            _count.value++
            _isLoading.value = false
        }
    }

    fun decrement() {
        screenModelScope.launch {
            _isLoading.value = true
            delay(500)
            _count.value--
            _isLoading.value = false
        }
    }

    override fun onDispose() {
        // Очистка ресурсов при уничтожении экрана
        super.onDispose()
        println("MainScreenModel disposed")
    }
}
