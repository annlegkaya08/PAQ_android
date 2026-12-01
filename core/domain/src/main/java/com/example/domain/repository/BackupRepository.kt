package com.example.domain.repository

//файл с некорректными данными
class BackupFormatException(message: String, cause: Throwable? = null) : IllegalArgumentException(message, cause)

//экспорт и восстановление данных пользователя через json
interface BackupRepository {
    suspend fun export(): String

    suspend fun restore(json: String)
}