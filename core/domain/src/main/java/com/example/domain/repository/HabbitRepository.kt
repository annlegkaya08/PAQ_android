package com.example.domain.repository

import com.example.domain.model.Habit
import com.example.domain.model.HabitId
import com.example.domain.model.HabitMark

import kotlinx.coroutines.flow.Flow
import java.time.Instant
import java.time.LocalDate

interface HabitRepository {
    fun observeActive(): Flow<List<Habit>>

    //отметки за N интервал для всех привычек
    fun observeMarks(from: LocalDate, to: LocalDate): Flow<List<HabitMark>>

    suspend fun get(id: HabitId): Habit?

    suspend fun save(habit: Habit)
    suspend fun setCount(habitId: HabitId, date: LocalDate, count: Int, updatedAt: Instant)
}
