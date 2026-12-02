package com.udistrital.appsm.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ControlUiState(
    val maxTemp: Float = 30f,
    val minHumidity: Float = 40f,
    val waterPump1: Boolean = true,
    val ventilationFans: Boolean = false
)

class ControlViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ControlUiState())
    val uiState: StateFlow<ControlUiState> = _uiState.asStateFlow()

    fun updateMaxTemp(newTemp: Float) {
        _uiState.value = _uiState.value.copy(maxTemp = newTemp)
    }

    fun updateMinHumidity(newHumidity: Float) {
        _uiState.value = _uiState.value.copy(minHumidity = newHumidity)
    }

    fun updateWaterPump1(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(waterPump1 = enabled)
    }

    fun updateVentilationFans(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(ventilationFans = enabled)
    }
}
