package com.udistrital.appsm.domain.model

/**
 * Entidad principal de Usuario en el dominio.
 * Representa al administrador que inicia sesión.
 */
data class User(
    val id: String,
    val name: String,
    val email: String,
    val token: String // Token de autenticación para la API REST
)
