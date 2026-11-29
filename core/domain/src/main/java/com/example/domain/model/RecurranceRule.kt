package com.example.domain.model

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalTime
import java.time.Month
import java.time.ZoneId

sealed interface RecurrenceRule {
    data object Daily : RecurrenceRule

    data class Weekly(val days: Set<DayOfWeek>) : RecurrenceRule
    data class MonthlyDay(val day: Int) : RecurrenceRule

    //повтор каждый N день с даты старта
    data class IntervalDays(val n: Int) : RecurrenceRule
    data class IntervalWeeks(val n: Int) : RecurrenceRule
    data object MonthlyLast : RecurrenceRule

    data class Yearly(val month: Month, val day: Int) : RecurrenceRule
}

fun RecurrenceRule.validationError(): String? = when (this) {
    RecurrenceRule.Daily -> null
    RecurrenceRule.MonthlyLast -> null
    is RecurrenceRule.Weekly -> if (days.isEmpty()) "weekly rule needs at least one day" else null
    is RecurrenceRule.MonthlyDay -> if (day !in 1..31) "day of month must be in 1..31" else null
    is RecurrenceRule.IntervalDays -> if (n < 1) "interval must be >= 1 day" else null
    is RecurrenceRule.IntervalWeeks -> if (n < 1) "interval must be >= 1 week" else null
    is RecurrenceRule.Yearly ->
        if (day !in 1..month.maxLength()) "invalid day $day for month $month" else null
}

data class Schedule(
    val rule: RecurrenceRule?,
    val startDate: LocalDate,
    val timeOfDay: LocalTime?,
    val zone: ZoneId,
    val endDate: LocalDate? = null,
)
