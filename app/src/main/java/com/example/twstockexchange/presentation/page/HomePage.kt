package com.example.twstockexchange.presentation.page

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.twstockexchange.presentation.view_model.StockViewModel
import com.example.twstockexchange.presentation.view_model.StockViewModelFactory
import com.example.twstockexchange.domain.entity.StockUIModel
import com.example.twstockexchange.presentation.component.StockCard
import com.example.twstockexchange.presentation.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomePage() {
    val context = LocalContext.current
    val factory = remember { StockViewModelFactory(context) }
    val viewModel: StockViewModel = viewModel(factory = factory)
    val stockUIModels = viewModel.stockUIModels
    val isLoading = viewModel.isLoading.value
    var showDialog by remember { mutableStateOf(false) }
    var selectedStock by remember { mutableStateOf<StockUIModel?>(null) }

    val sheetState = rememberModalBottomSheetState()
    var showSheet by remember { mutableStateOf(false) }

    AppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("股票列表") },
                    actions = {
                        IconButton(onClick = { showSheet = true }) {
                            Icon(Icons.Default.Menu, contentDescription = "排序")
                        }
                    }
                )
            }
        ) {
            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(it),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                Column(
                    modifier = Modifier.padding(it)
                ) {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(stockUIModels) { item ->
                            StockCard(item) {
                                showDialog = true
                                selectedStock = item
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        ShowStockDialog(
            onDismissRequest = {
                showDialog = false
                selectedStock = null
            },
            selectedStock = selectedStock?: return
        )
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Button(
                    onClick = {
                        viewModel.sortByCodeDesc()
                        showSheet = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("依股票代號降序")
                }
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = {
                        viewModel.sortByCodeAsc()
                        showSheet = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("依股票代號升序")
                }
            }
        }
    }
}

@Composable
fun ShowStockDialog(
    onDismissRequest: () -> Unit,
    selectedStock: StockUIModel
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        title = { Text(selectedStock.name) },
        text = {
            Column {
                Text(
                    "本益比: ${selectedStock.peRatio}",
                    fontSize = 16.sp
                )
                Text(
                    "殖利率(%): ${selectedStock.dividendYield} %",
                    fontSize = 16.sp
                )
                Text(
                    "股價淨值比: ${selectedStock.pbRatio}",
                    fontSize = 16.sp
                )
            }

        },
        confirmButton = {
            OutlinedButton(onClick = onDismissRequest) {
                Text("OK")
            }
        }
    )
}