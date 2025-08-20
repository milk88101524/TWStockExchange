package com.example.twstockexchange.domain.entity

data class StockUIModel(
    val code: String,
    val name: String,
    val tradeVolume: String,
    val tradeValue: String,
    val openingPrice: String,
    val highestPrice: String,
    val lowestPrice: String,
    val closingPrice: String,
    val change: String,
    val transaction: String,

    val monthlyAveragePrice: Double,

    val peRatio: String,
    val dividendYield: String,
    val pbRatio: String,

    val isAboveMonthlyAvg: Boolean,
    val isChangePositive: Boolean
)
