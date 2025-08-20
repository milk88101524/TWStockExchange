package com.example.twstockexchange

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.twstockexchange.model.StockDayAll
import com.example.twstockexchange.model.StockDayAvgAll
import com.example.twstockexchange.model.StockUIModel

@Composable
fun StockCard(stock: StockUIModel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp, top = 4.dp, bottom = 4.dp),
        onClick = onClick,
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(stock.code)
            Text(
                stock.name,
                fontSize = 30.sp
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("開盤: ${stock.openingPrice}")
                Text(
                    text = "收盤價: ${stock.closingPrice}",
                    color = if (stock.isAboveMonthlyAvg) Color.Red else Color.Green
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("最高價: ${stock.highestPrice}")
                Text("最低價: ${stock.lowestPrice}")
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 3.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "漲跌價差: ${stock.change}",
                    color = if (stock.isChangePositive) Color.Red else Color.Green
                )
                Text("月均價: ${stock.monthlyAveragePrice}")
            }
            Spacer(modifier = Modifier.padding(3.dp))
            Text("成交筆數: ${stock.transaction}")
            Text("成交股數: ${stock.tradeVolume}")
            Text("成交金額: ${stock.tradeValue}")
        }
    }
}