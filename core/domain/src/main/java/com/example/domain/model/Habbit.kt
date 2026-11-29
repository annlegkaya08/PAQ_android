package com.example.domain.model

import java.time.Instant
import java.time.LocalDate

data class Habit(
    val id: HabitId,
    val title: String,
    val goal: HabitGoal,
    val createdAt: Instant,
    val updatedAt: Instant,
    val deletedAt: Instant? = null,
) {
    val isDeleted: Boolean get() = deletedAt != null
}
//TODO: Habbitvalidate
data class HabitMark(val habitId: HabitId, val date: LocalDate, val count: Int)
data class HabitDraft(
    val title: String,
    val target: Int,
    val period: GoalPeriod,
    val unit: String?,
) {
    fun validate(): HabitDraft {
        val trimmed = title.trim()
        require(trimmed.isNotEmpty()) { "Название привычки не может быть пустым" }
        require(trimmed.length <= MAX_TITLE) { "Название длиннее $MAX_TITLE знаков" }
        require(target in 1..MAX_TARGET) { "Цель должна быть от 1 до $MAX_TARGET" }
        val cleanUnit = unit?.trim()?.takeIf { it.isNotEmpty() }
        require(cleanUnit == null || cleanUnit.length <= MAX_UNIT) { "Единица длиннее $MAX_UNIT знаков" }
        return copy(title = trimmed, unit = cleanUnit)
    }

    companion object {
        const val MAX_TITLE = 80
        const val MAX_TARGET = 999
        const val MAX_UNIT = 12
    }
}