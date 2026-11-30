package com.khyzhniak.currencyapp.data.repository

import com.khyzhniak.currencyapp.domain.model.ThemeMode
import com.khyzhniak.currencyapp.domain.repository.UserSettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeUserSettingsRepository : UserSettingsRepository {

    private val _mainCurrency = MutableStateFlow("UAH")
    override val mainCurrency: Flow<String> = _mainCurrency.asStateFlow()

    override suspend fun saveMainCurrency(currency: String) {
        _mainCurrency.value = currency
    }

    private val _themeMode = MutableStateFlow(ThemeMode.SYSTEM_THEME)
    override val themeMode: Flow<ThemeMode> = _themeMode.asStateFlow()

    override suspend fun saveThemeMode(theme: ThemeMode) {
        _themeMode.value = theme
    }
}
