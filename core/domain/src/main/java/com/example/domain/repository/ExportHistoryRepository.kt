package com.example.domain.repository

import kotlinx.coroutines.flow.Flow
import java.time.Instant

//для фримиум лимита
interface ExportHistoryRepository {
    fun observeLastExportAt(): Flow<Instant?>

    suspend fun setLastExportAt(at: Instant)
}