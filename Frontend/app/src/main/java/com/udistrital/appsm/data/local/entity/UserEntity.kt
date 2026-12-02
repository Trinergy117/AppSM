package com.udistrital.appsm.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val email: String,
    val name: String,
    val password: String,
    val createdAt: Long = System.currentTimeMillis()
)
