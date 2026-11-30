package com.example.domain.model

import java.time.DayOfWeek
import java.time.LocalDate

data class HeatmapCell(val date: LocalDate, val count: Int, val level: Int, val isFuture: Boolean)

data class HeatmapWeek(val cells: List<HeatmapCell>) {
    val start: LocalDate get() = cells.first().date
}

object HabitHeatmap {
    const val MAX_LEVEL = 4  //1-мало 4-наибольший счет
    fun level(goal: HabitGoal, count: Int): Int {
        if (count <= 0) return 0
        val reference = if (goal.period == GoalPeriod.DAY) goal.target else 1
        val ratio = count.toDouble() / reference
        return when {
            ratio >= 1.0 -> 4
            ratio > 2.0 / 3.0 -> 3
            ratio > 1.0 / 3.0 -> 2
            else -> 1
        }
    }

    fun build(
        goal: HabitGoal,
        marks: Map<LocalDate, Int>,
        today: LocalDate,
        firstDay: DayOfWeek,
        weeks: Int,
    ): List<HeatmapWeek> {
        require(weeks > 0) { "weeks must be positive" }
        val currentStart = HabitProgress.weekStart(today, firstDay)
        return (weeks - 1 downTo 0).map { back ->
            val start = currentStart.minusWeeks(back.toLong())
            HeatmapWeek(
                (0L..6L).map { offset ->
                    val date = start.plusDays(offset)
                    val future = date.isAfter(today)
                    val count = if (future) 0 else marks[date] ?: 0
                    HeatmapCell(date, count, if (future) 0 else level(goal, count), future)
                },
            )
        }
    }

    fun rangeStart(today: LocalDate, firstDay: DayOfWeek, weeks: Int): LocalDate =
        HabitProgress.weekStart(today, firstDay).minusWeeks((weeks - 1).toLong())

   //стрик не заканчивается сразу же сегодня
    fun currentStreak(marks: Map<LocalDate, Int>, today: LocalDate): Int {
        var day = if ((marks[today] ?: 0) > 0) today else today.minusDays(1)
        var streak = 0
        while ((marks[day] ?: 0) > 0) {
            streak++
            day = day.minusDays(1)
        }
        return streak
    }
}
