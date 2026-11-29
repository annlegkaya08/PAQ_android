package com.example.domain.model
enum class GoalPeriod { DAY, WEEK }
data class HabitGoal(val target: Int, val period: GoalPeriod, val unit: String? = null)