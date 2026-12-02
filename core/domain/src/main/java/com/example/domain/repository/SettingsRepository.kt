package com.example.domain.repository

import com.example.domain.model.AppSettings
import com.example.domain.model.ThemeMode
import com.example.domain.model.WizardAnswers
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun observeThemeMode(): Flow<ThemeMode>

    fun observeOnboardingCompleted(): Flow<Boolean>

    fun observeSettings(): Flow<AppSettings>

    suspend fun updateSettings(transform: (AppSettings) -> AppSettings)

    //помечает онбординг пройденным
    suspend fun completeOnboarding(answers: WizardAnswers)
}
