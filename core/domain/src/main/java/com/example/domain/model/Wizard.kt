package com.example.domain.model

//вопрос 1: что для пользователя значит больше всего
enum class WizardFocus { HABITS, TASKS, NOTES, ALL }

//вопрос 2: как часто планирует
enum class PlanningFrequency { DAILY, SEVERAL_PER_DAY, AS_NEEDED }

//вопрос 3: чем пользуется чаще всего. Пока только сохраняется (для будущей персонализации)
enum class PlannerTool { BULLET_JOURNAL, CALENDAR, PLANNER }

//вопрос 4: тема оформления. SYSTEM — значение по умолчанию до ответа на вопрос
enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class WizardAnswers(
    val focus: WizardFocus,
    val frequency: PlanningFrequency,
    val tool: PlannerTool,
    val theme: ThemeMode,
)
