package com.khyzhniak.currencyapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "currency_history",
    primaryKeys = ["date","baseCurrency","targetCurrency"])
data class CurrencyHistory (
    val date: String,
    val baseCurrency: String,
    val targetCurrency: String,
    val rate: Double
)