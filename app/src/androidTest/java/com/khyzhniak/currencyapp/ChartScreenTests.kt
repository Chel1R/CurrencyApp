package com.khyzhniak.currencyapp

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.khyzhniak.currencyapp.domain.model.DateRangePreset
import com.khyzhniak.currencyapp.ui.screens.graph.GraphCard
import org.junit.Assert
import org.junit.Rule
import org.junit.Test

class ChartScreenTests {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun flipChipIsSelectedWhenCorrectPresetIsClicked(){
        val selectedPreset = mutableStateOf(DateRangePreset.ONE_WEEK)

        composeRule.setContent {
            GraphCard(
                fromCurrency = "UAH",
                toCurrency = "USD",
                historyRates = listOf(),
                onFromCurrencyClick = {},
                onToCurrencyClick = {},
                selectedPreset = selectedPreset.value,
                onDataRangePresetChange = { newPreset -> selectedPreset.value = newPreset }
            )
        }

        composeRule.onNodeWithText("7D").assertIsSelected()
        composeRule.onNodeWithText("1M").performClick()

        Assert.assertEquals(selectedPreset.value, DateRangePreset.ONE_MONTH)
        composeRule.onNodeWithText("1M").assertIsSelected()

    }
}