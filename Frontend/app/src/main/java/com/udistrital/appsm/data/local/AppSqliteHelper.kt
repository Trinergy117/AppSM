package com.udistrital.appsm.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.udistrital.appsm.domain.model.User

class AppSqliteHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE IF NOT EXISTS users (
                email TEXT PRIMARY KEY,
                name TEXT NOT NULL,
                password TEXT NOT NULL,
                created_at INTEGER NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS users")
        onCreate(db)
    }

    fun registerUser(name: String, email: String, password: String): Result<User> {
        val cleanEmail = email.trim().lowercase()
        val cleanName = name.trim()

        if (cleanName.isBlank() || cleanEmail.isBlank() || password.isBlank()) {
            return Result.failure(Exception("Por favor completa todos los campos"))
        }

        val db = writableDatabase
        return try {
            val cursor = db.rawQuery("SELECT 1 FROM users WHERE LOWER(email) = ?", arrayOf(cleanEmail))
            val exists = cursor.use { it.count > 0 }
            if (exists) {
                Result.failure(Exception("El correo ya se encuentra registrado"))
            } else {
                val statement = db.compileStatement("INSERT INTO users (email, name, password, created_at) VALUES (?, ?, ?, ?)")
                statement.bindString(1, cleanEmail)
                statement.bindString(2, cleanName)
                statement.bindString(3, password)
                statement.bindLong(4, System.currentTimeMillis())
                statement.executeInsert()

                val user = User(
                    id = cleanEmail,
                    name = cleanName,
                    email = cleanEmail,
                    token = "token_${System.currentTimeMillis()}"
                )
                Result.success(user)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun loginUser(email: String, password: String): Result<User> {
        val cleanEmail = email.trim().lowercase()
        val db = readableDatabase
        return try {
            val cursor = db.rawQuery("SELECT name, password FROM users WHERE LOWER(email) = ?", arrayOf(cleanEmail))
            cursor.use { c ->
                if (c.moveToFirst()) {
                    val dbName = c.getString(0)
                    val dbPassword = c.getString(1)
                    if (dbPassword == password) {
                        val user = User(
                            id = cleanEmail,
                            name = dbName,
                            email = cleanEmail,
                            token = "token_${System.currentTimeMillis()}"
                        )
                        Result.success(user)
                    } else {
                        Result.failure(Exception("Contraseña incorrecta"))
                    }
                } else {
                    Result.failure(Exception("Usuario no registrado"))
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    companion object {
        private const val DATABASE_NAME = "app_sm.db"
        private const val DATABASE_VERSION = 1

        @Volatile
        private var INSTANCE: AppSqliteHelper? = null

        fun getInstance(context: Context): AppSqliteHelper {
            return INSTANCE ?: synchronized(this) {
                val instance = AppSqliteHelper(context.applicationContext)
                INSTANCE = instance
                instance
            }
        }
    }
}
