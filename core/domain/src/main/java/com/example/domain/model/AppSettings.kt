package com.example.domain.model

import java.time.DayOfWeek

enum class TextSize(val scale: Float) { SMALL(0.9f), NORMAL(1f), LARGE(1.15f), EXTRA_LARGE(1.3f) }

enum class DateStyle { SHORT, MEDIUM, LONG, ISO }

data class AppSettings(
    val textSize: TextSize = TextSize.NORMAL,
    val firstDayOfWeek: DayOfWeek = DayOfWeek.MONDAY,
    val dateStyle: DateStyle = DateStyle.MEDIUM,
    val alarmVibrate: Boolean = true,
    val alarmDurationSec: Int = 30,
//TODO(): темы
)
