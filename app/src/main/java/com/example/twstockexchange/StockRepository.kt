package com.example.twstockexchange

import android.content.Context
import android.util.Log
import com.example.twstockexchange.model.BwibbuAll
import com.example.twstockexchange.model.StockDayAll
import com.example.twstockexchange.model.StockDayAvgAll
import kotlinx.serialization.json.Json

class StockRepository(private val context: Context) {
    private val bwibbuAlls = mutableListOf<BwibbuAll>()
    private val stockDayAlls = mutableListOf<StockDayAll>()
    private val stockDayAvgAlls = mutableListOf<StockDayAvgAll>()

    init {
        if (bwibbuAlls.isEmpty()) {
            loadBwibbuAlls()
        }

        if (stockDayAlls.isEmpty()) {
            loadStockDayAlls()
        }

        if (stockDayAvgAlls.isEmpty()) {
            loadStockDayAvgAlls()
        }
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

    fun getBwibbuAll(): List<BwibbuAll> = bwibbuAlls

    fun getStockDayAll(): List<StockDayAll> = stockDayAlls

    fun getStockDayAvgAll(): List<StockDayAvgAll> = stockDayAvgAlls
}