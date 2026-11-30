package com.udistrital.appsm.data.network.model

/**
 * Data Transfer Objects (DTO) para la autenticación (Login/Register) mediante la API REST.
 */
data class LoginRequestDto(
    val email: String,
    val password: String
)

data class RegisterRequestDto(
    val name: String,
    val email: String,
    val password: String
)

data class AuthResponseDto(
    val id: String,
    val name: String,
    val email: String,
    val token: String
)
