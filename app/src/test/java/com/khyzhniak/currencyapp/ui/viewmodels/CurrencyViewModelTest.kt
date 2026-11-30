package com.khyzhniak.currencyapp.ui.viewmodels

import com.khyzhniak.currencyapp.data.repository.FakeCurrencyRepository
import com.khyzhniak.currencyapp.data.repository.FakeUserSettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CurrencyViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var fakeRepository: FakeCurrencyRepository
    private lateinit var fakeSettingsRepository: FakeUserSettingsRepository
    private lateinit var viewModel: CurrencyViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        fakeRepository = FakeCurrencyRepository()
        fakeSettingsRepository = FakeUserSettingsRepository()
        viewModel = CurrencyViewModel(fakeRepository, fakeSettingsRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `onAmountChange updates fromAmountState`() = runTest {
        viewModel.onAmountChange("100")
        assertEquals("100", viewModel.fromAmountState.value)
        assertEquals(ConvertDirection.FROM, viewModel.convertedDirection.value)
    }

    @Test
    fun `onSwap swaps base and target currencies`() = runTest {
        viewModel.fromCurrency.value = "UAH"
        viewModel.toCurrency.value = "USD"

        viewModel.onSwap()

        assertEquals("USD", viewModel.fromCurrency.value)
        assertEquals("UAH", viewModel.toCurrency.value)
    }
}
