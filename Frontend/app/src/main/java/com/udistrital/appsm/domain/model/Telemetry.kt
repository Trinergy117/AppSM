package com.udistrital.appsm.domain.model

/**
 * Entidad principal de Telemetría en el dominio.
 * Representa el estado actual del domo (temperatura, humedad, pH, etc).
 */
data class Telemetry(
    val temperature: Double,
    val humidity: Double,
    val phLevel: Double,
    val timestamp: Long,
    val status: TelemetryStatus
)

enum class TelemetryStatus {
    NORMAL, WARNING, CRITICAL
}
