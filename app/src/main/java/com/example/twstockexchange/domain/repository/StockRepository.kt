package com.example.twstockexchange.domain.repository

import com.example.twstockexchange.domain.entity.BwibbuAll
import com.example.twstockexchange.domain.entity.StockDayAll
import com.example.twstockexchange.domain.entity.StockDayAvgAll

// domain/repository/StockRepository.kt
interface StockRepository {
    fun getBwibbuAll(): List<BwibbuAll>
    fun getStockDayAll(): List<StockDayAll>
    fun getStockDayAvgAll(): List<StockDayAvgAll>
}
