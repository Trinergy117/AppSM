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
        // Al instanciarse el ViewModel, empezamos a "escuchar" datos
        startMockTelemetryStream()
    }

    private fun startMockTelemetryStream() {
        viewModelScope.launch {
            // Simulamos datos iniciales normales
            var currentTemp = 24.0
            var currentHum = 60.0
            var currentCo2 = 400.0

            while (true) {
                // Generar datos ligeramente aleatorios usando kotlin.random.Random
                currentTemp += kotlin.random.Random.nextDouble(-0.5, 0.5)
                currentHum += kotlin.random.Random.nextDouble(-2.0, 2.0)
                currentCo2 += kotlin.random.Random.nextDouble(-10.0, 20.0)

                // Lógica simple de estado (para simular advertencias)
                val status = when {
                    currentTemp > 28.0 || currentCo2 > 1000.0 -> TelemetryStatus.WARNING
                    currentTemp > 35.0 -> TelemetryStatus.CRITICAL
                    else -> TelemetryStatus.NORMAL
                }

                val newTelemetry = Telemetry(
                    temperature = currentTemp,
                    humidity = currentHum,
                    co2Level = currentCo2,
                    timestamp = System.currentTimeMillis(),
                    status = status
                )

                _uiState.value = DashboardUiState.Success(newTelemetry)

                // Simular que recibimos un dato nuevo cada 3 segundos
                delay(3000)
            }
        }
    }

    fun downloadReport() {
        // Aquí iría la lógica para generar el PDF/Excel
        // Por ahora lo simulamos imprimiendo en el Log de Android
        println("Simulando descarga de reporte de la telemetría actual...")
    }
}

// Estados posibles de la pantalla del Dashboard
sealed class DashboardUiState {
    object Loading : DashboardUiState()
    data class Success(val telemetry: Telemetry) : DashboardUiState()
    data class Error(val message: String) : DashboardUiState()
}
