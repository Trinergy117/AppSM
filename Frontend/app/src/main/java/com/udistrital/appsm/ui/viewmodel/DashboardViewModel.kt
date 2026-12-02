package com.udistrital.appsm.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.udistrital.appsm.domain.model.Telemetry
import com.udistrital.appsm.domain.model.TelemetryStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel para gestionar el estado del Dashboard (Lecturas de sensores).
 * Simula la recepción de datos continuos desde la API/ESP32.
 */
class DashboardViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<DashboardUiState>(DashboardUiState.Loading)
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        startMockTelemetryStream()
    }

    private fun startMockTelemetryStream() {
        viewModelScope.launch {
            var currentTemp = 24.0
            var currentHum = 60.0
            var currentPh = 6.0

            while (true) {
                currentTemp += kotlin.random.Random.nextDouble(-0.5, 0.5)
                currentHum += kotlin.random.Random.nextDouble(-2.0, 2.0)
                currentPh += kotlin.random.Random.nextDouble(-0.1, 0.1)

                val status = when {
                    currentTemp > 35.0 || currentPh < 5.0 || currentPh > 7.0 -> TelemetryStatus.CRITICAL
                    currentTemp > 28.0 || currentPh < 5.5 || currentPh > 6.5 -> TelemetryStatus.WARNING
                    else -> TelemetryStatus.NORMAL
                }

                val newTelemetry = Telemetry(
                    temperature = currentTemp,
                    humidity = currentHum,
                    phLevel = currentPh,
                    timestamp = System.currentTimeMillis(),
                    status = status
                )

                _uiState.value = DashboardUiState.Success(newTelemetry)

                delay(3000)
            }
        }
    }

    fun downloadReport() {
        println("Simulando descarga de reporte de la telemetría actual...")
    }
}

sealed class DashboardUiState {
    object Loading : DashboardUiState()
    data class Success(val telemetry: Telemetry) : DashboardUiState()
    data class Error(val message: String) : DashboardUiState()
}
