package com.example.twstockexchange

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.twstockexchange.model.BwibbuAll
import com.example.twstockexchange.model.StockDayAll
import com.example.twstockexchange.model.StockDayAvgAll
import com.example.twstockexchange.model.StockUIModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class StockViewModel(app: Context) : ViewModel() {
    private val stockRepository = StockRepository(app)
    private val bwibbuAlls = mutableStateListOf<BwibbuAll>()
    private val stockDayAlls = mutableStateListOf<StockDayAll>()
    private val stockDayAvgAlls = mutableStateListOf<StockDayAvgAll>()
    val stockUIModels = mutableStateListOf<StockUIModel>()

    val isLoading = mutableStateOf(true)

    init {
        viewModelScope.launch {
            // IO 執行，不阻塞主執行緒
            withContext(Dispatchers.IO) {
                bwibbuAlls.addAll(stockRepository.getBwibbuAll())
                stockDayAlls.addAll(stockRepository.getStockDayAll())
                stockDayAvgAlls.addAll(stockRepository.getStockDayAvgAll())
                buildUIModel()
            }

            isLoading.value = false
        }
    }

    private fun buildUIModel() {
        stockDayAlls.forEach { stockDayAll ->
            val avgs = stockDayAvgAlls.find { it.code == stockDayAll.code }
            val bwibbus = bwibbuAlls.find { it.code == stockDayAll.code }
            mergeUIModel(stockDayAll, avgs, bwibbus)
        }

        stockUIModels.sortByDescending { it.code }
    }

    private fun mergeUIModel(
        stockDayAll: StockDayAll,
        stockDayAvgAll: StockDayAvgAll?,
        bwibbuAll: BwibbuAll?
    ) {
        val closingPrice = stockDayAll.closingPrice.toDoubleOrNull() ?: 0.0
        val monthlyAveragePrice = stockDayAvgAll?.monthlyAveragePrice?.toDoubleOrNull() ?: 0.0

        val peRatio = bwibbuAll?.peRatio ?: "0.0"
        val dividendYield = bwibbuAll?.dividendYield ?: "0.0"
        val pbRatio = bwibbuAll?.pbRatio ?: "0.0"

        stockUIModels.add(StockUIModel(
            code = stockDayAll.code,
            name = stockDayAll.name,
            tradeVolume = stockDayAll.tradeVolume,
            tradeValue = stockDayAll.tradeValue,
            openingPrice = stockDayAll.openingPrice,
            highestPrice = stockDayAll.highestPrice,
            lowestPrice = stockDayAll.lowestPrice,
            closingPrice = stockDayAll.closingPrice,
            change = stockDayAll.change,
            transaction = stockDayAll.transaction,
            monthlyAveragePrice = monthlyAveragePrice,
            peRatio = peRatio,
            dividendYield = dividendYield,
            pbRatio = pbRatio,
            isAboveMonthlyAvg = closingPrice > monthlyAveragePrice,
            isChangePositive = stockDayAll.change.toDouble() > 0
        ))
    }

    fun sortByCodeAsc() {
        stockUIModels.sortBy { it.code }
    }

    fun sortByCodeDesc() {
        stockUIModels.sortByDescending { it.code }
    }

}