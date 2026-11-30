package com.khyzhniak.currencyapp.data.repository

import com.khyzhniak.currencyapp.domain.model.CurrencyRates
import com.khyzhniak.currencyapp.domain.model.DateRange
import com.khyzhniak.currencyapp.domain.model.HistoryGroup
import com.khyzhniak.currencyapp.domain.model.HistoryRates
import com.khyzhniak.currencyapp.domain.repository.CurrencyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeCurrencyRepository : CurrencyRepository {

    private val _rates = MutableStateFlow<List<CurrencyRates>>(
        listOf(
            CurrencyRates(base = "USD", code = "UAH", rate = 40.0, date = "2026-01-01"),
            CurrencyRates(base = "USD", code = "USD", rate = 1.0, date = "2026-01-01"),
            CurrencyRates(base = "USD", code = "EUR", rate = 0.92, date = "2026-01-01")
        )
    )

    private val _historyRates = MutableStateFlow<List<HistoryRates>>(
        listOf(
            HistoryRates(date = "2026-01-01", baseCurrency = "USD", targetCurrency = "UAH", rate = 40.0),
            HistoryRates(date = "2026-01-02", baseCurrency = "USD", targetCurrency = "UAH", rate = 40.5)
        )
    )

    var refreshRatesCalled = false
        private set

    var refreshHistoryRatesCalled = false
        private set

    override fun observeRates(): Flow<List<CurrencyRates>> = _rates.asStateFlow()

    override suspend fun refreshRates() {
        refreshRatesCalled = true
    }

    override fun observeHistoryRates(
        base: String,
        target: String,
        dateRange: DateRange
    ): Flow<List<HistoryRates>> = _historyRates.asStateFlow()

    override suspend fun refreshHistoryRates(
        base: String,
        target: String,
        dateRange: DateRange,
        group: HistoryGroup
    ) {
        refreshHistoryRatesCalled = true
    }

    fun setRates(rates: List<CurrencyRates>) {
        _rates.value = rates
    }

    fun setHistoryRates(history: List<HistoryRates>) {
        _historyRates.value = history
    }
}
