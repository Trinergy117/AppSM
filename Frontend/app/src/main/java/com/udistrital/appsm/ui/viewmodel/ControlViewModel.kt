package com.udistrital.appsm.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ControlUiState(
    val minTemp: String = "18",
    val maxTemp: String = "22",
    val minHumidity: String = "50",
    val maxHumidity: String = "70",
    val minPh: String = "5.5",
    val maxPh: String = "6.5",
    val waterPump1: Boolean = true,
    val ventilationFans: Boolean = false
)

class ControlViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ControlUiState())
    val uiState: StateFlow<ControlUiState> = _uiState.asStateFlow()

    fun updateMinTemp(value: String) {
        _uiState.value = _uiState.value.copy(minTemp = value)
    }

    fun updateMaxTemp(value: String) {
        _uiState.value = _uiState.value.copy(maxTemp = value)
    }

    fun updateMinHumidity(value: String) {
        _uiState.value = _uiState.value.copy(minHumidity = value)
    }

    fun updateMaxHumidity(value: String) {
        _uiState.value = _uiState.value.copy(maxHumidity = value)
    }

    fun updateMinPh(value: String) {
        _uiState.value = _uiState.value.copy(minPh = value)
    }

    fun updateMaxPh(value: String) {
        _uiState.value = _uiState.value.copy(maxPh = value)
    }

    fun updateWaterPump1(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(waterPump1 = enabled)
    }

    fun updateVentilationFans(enabled: Boolean) {
        _uiState.value = _uiState.value.copy(ventilationFans = enabled)
    }
}
