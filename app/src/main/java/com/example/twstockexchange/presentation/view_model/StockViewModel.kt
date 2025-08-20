package com.example.twstockexchange.presentation.view_model

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.twstockexchange.data.repository.StockRepositoryImpl
import com.example.twstockexchange.domain.entity.BwibbuAll
import com.example.twstockexchange.domain.entity.StockDayAll
import com.example.twstockexchange.domain.entity.StockDayAvgAll
import com.example.twstockexchange.domain.entity.StockUIModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class StockViewModel(app: Context) : ViewModel() {
    private val stockRepository = StockRepositoryImpl(app)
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

        stockUIModels.add(
            StockUIModel(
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
            )
        )
    }

    fun sortByCodeAsc() {
        stockUIModels.sortBy { it.code }
    }

    fun sortByCodeDesc() {
        stockUIModels.sortByDescending { it.code }
    }

}