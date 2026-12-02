package com.example.domain.repository

import com.example.domain.model.EventId
import com.example.domain.model.TaskEvent
import com.example.domain.model.TaskId
import kotlinx.coroutines.flow.Flow
import java.time.Instant
import java.time.LocalDate

interface EventRepository {
    suspend fun get(id: EventId): TaskEvent?

    suspend fun existingOccurrenceDates(taskId: TaskId, from: LocalDate, to: LocalDate): Set<LocalDate>

    suspend fun insertAll(events: List<TaskEvent>)


    //Удаляет только PENDING-события задачи с occurrenceDate >= [fromDate]
    suspend fun deletePendingFromDate(taskId: TaskId, fromDate: LocalDate)

    //помечает MISSED все PENDING-события, чье врея раньше
    suspend fun markPastPendingMissed(before: Instant, now: Instant): Int

    suspend fun update(event: TaskEvent)

    fun observeBetween(from: Instant, to: Instant): Flow<List<TaskEvent>>

    //выполненные события в полуинтервале
    fun observeCompletedBetween(from: Instant, to: Instant): Flow<List<TaskEvent>>
}
