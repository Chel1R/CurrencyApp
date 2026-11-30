package com.khyzhniak.currencyapp.domain.repository

import com.khyzhniak.currencyapp.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface UserSettingsRepository {
    val mainCurrency: Flow<String>
    suspend fun saveMainCurrency(currency: String)

    val themeMode: Flow<ThemeMode>
    suspend fun saveThemeMode(theme: ThemeMode)
}
