package com.udistrital.appsm.domain.model

/**
 * Entidad principal de Telemetría en el dominio.
 * Representa el estado actual del domo (temperatura, humedad, etc).
 */
data class Telemetry(
    val temperature: Double,
    val humidity: Double,
    val co2Level: Double,
    val timestamp: Long,
    val status: TelemetryStatus
)

enum class TelemetryStatus {
    NORMAL, WARNING, CRITICAL
}
