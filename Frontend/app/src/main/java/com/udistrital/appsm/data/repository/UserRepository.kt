package com.udistrital.appsm.data.repository

import android.content.Context
import com.udistrital.appsm.data.local.AppSqliteHelper
import com.udistrital.appsm.domain.model.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository(context: Context) {

    private val dbHelper = AppSqliteHelper.getInstance(context)

    suspend fun registerUser(name: String, email: String, password: String): Result<User> {
        return withContext(Dispatchers.IO) {
            dbHelper.registerUser(name, email, password)
        }
    }

    suspend fun loginUser(email: String, password: String): Result<User> {
        return withContext(Dispatchers.IO) {
            dbHelper.loginUser(email, password)
        }
    }
}
