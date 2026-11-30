package com.udistrital.appsm.data.network.model

/**
 * Data Transfer Object (DTO) que mapea la respuesta de la telemetría desde la API.
 * Los nombres de las variables suelen coincidir exactamente con el JSON que retorna el backend.
 */
data class TelemetryDto(
    val temp: Double,
    val hum: Double,
    val co2: Double,
    val time: Long
)
