package com.example.domain.model

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

//привычки хранятся по дням
//прогресс первого дня считывается из настреок
object HabitProgress {

    fun weekStart(date: LocalDate, firstDay: DayOfWeek): LocalDate =
        date.with(TemporalAdjusters.previousOrSame(firstDay))

    fun total(goal: HabitGoal, marks: Map<LocalDate, Int>, date: LocalDate, firstDay: DayOfWeek): Int =
        when (goal.period) {
            GoalPeriod.DAY -> marks[date] ?: 0
            GoalPeriod.WEEK -> {
                val start = weekStart(date, firstDay)
                val end = start.plusDays(6)
                marks.filterKeys { it >= start && it <= end }.values.sum()
            }
        }

    fun isReached(goal: HabitGoal, marks: Map<LocalDate, Int>, date: LocalDate, firstDay: DayOfWeek): Boolean =
        total(goal, marks, date, firstDay) >= goal.target
}
