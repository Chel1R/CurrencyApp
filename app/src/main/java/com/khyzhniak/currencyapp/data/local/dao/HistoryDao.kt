package com.khyzhniak.currencyapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Upsert
import com.khyzhniak.currencyapp.data.local.entity.CurrencyHistory
import kotlinx.coroutines.flow.Flow


@Dao
interface HistoryDao {
    @Upsert
    suspend fun saveHistory(rates : List<CurrencyHistory>)

    @Query("""SELECT * FROM currency_history 
        WHERE baseCurrency = :base AND targetCurrency = :target AND date between :from AND :to ORDER by date ASC""")
    fun loadHistory(
        base : String,
        target : String,
        from : String,
        to : String,
    ) : Flow<List<CurrencyHistory>>
}