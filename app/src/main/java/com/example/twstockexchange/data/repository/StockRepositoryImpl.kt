package com.example.twstockexchange.data.repository

import android.content.Context
import com.example.twstockexchange.domain.entity.BwibbuAll
import com.example.twstockexchange.domain.entity.StockDayAll
import com.example.twstockexchange.domain.entity.StockDayAvgAll
import com.example.twstockexchange.domain.repository.StockRepository
import kotlinx.serialization.json.Json

// data/repository/StockRepositoryImpl.kt
class StockRepositoryImpl(private val context: Context) : StockRepository {
    private val bwibbuAlls = mutableListOf<BwibbuAll>()
    private val stockDayAlls = mutableListOf<StockDayAll>()
    private val stockDayAvgAlls = mutableListOf<StockDayAvgAll>()

    init {
        if (bwibbuAlls.isEmpty()) loadBwibbuAlls()
        if (stockDayAlls.isEmpty()) loadStockDayAlls()
        if (stockDayAvgAlls.isEmpty()) loadStockDayAvgAlls()
    }

    private fun loadBwibbuAlls() {
        val jsonString = context.assets.open("BWIBBU_ALL.json")
            .bufferedReader().use { it.readText() }

        val loadedBwibbuAlls = Json.decodeFromString<List<BwibbuAll>>(jsonString)
        bwibbuAlls.addAll(loadedBwibbuAlls)
    }

    private fun loadStockDayAlls() {
        val jsonString = context.assets.open("STOCK_DAY_ALL.json")
            .bufferedReader().use { it.readText() }

        val loadedStockDayAlls = Json.decodeFromString<List<StockDayAll>>(jsonString)
        stockDayAlls.addAll(loadedStockDayAlls)
    }

    private fun loadStockDayAvgAlls() {
        val jsonString = context.assets.open("STOCK_DAY_AVG_ALL.json")
            .bufferedReader().use { it.readText() }

        val loadedStockDayAvgAlls = Json.decodeFromString<List<StockDayAvgAll>>(jsonString)
        stockDayAvgAlls.addAll(loadedStockDayAvgAlls)
    }

    override fun getBwibbuAll(): List<BwibbuAll> = bwibbuAlls
    override fun getStockDayAll(): List<StockDayAll> = stockDayAlls
    override fun getStockDayAvgAll(): List<StockDayAvgAll> = stockDayAvgAlls
}
