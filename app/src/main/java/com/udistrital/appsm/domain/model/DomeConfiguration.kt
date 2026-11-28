package com.udistrital.appsm.domain.model

/**
 * Entidad de Configuración en el dominio.
 * Maneja los umbrales para las notificaciones de emergencia.
 */
data class DomeConfiguration(
    val maxTemperature: Double,
    val minTemperature: Double,
    val maxHumidity: Double,
    val minHumidity: Double
)
