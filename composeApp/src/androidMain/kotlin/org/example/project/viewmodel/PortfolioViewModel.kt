package org.example.project.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import org.example.project.entities.PortfolioItem
import org.example.project.repository.PortfolioRepository
import org.example.project.trade.components.TradeType

class PortfolioViewModel(
    private val portfolioRepository: PortfolioRepository
) : ViewModel() {

    val portfolioItems: Flow<List<PortfolioItem>> = portfolioRepository.getAllPortfolioItems()
    val totalPortfolioValue: Flow<Double> = portfolioRepository.getTotalPortfolioValue()

    private val _tradeResult = MutableStateFlow<TradeResult?>(null)
    val tradeResult: StateFlow<TradeResult?> = _tradeResult

    private val _refreshTrigger = MutableStateFlow(0)

    val portfolioChange: Flow<Double> = portfolioItems.map { items ->
        0.0
    }

    fun executeTrade(
        stockName: String,
        quantity: Int,
        price: Double,
        type: TradeType
    ) {
        viewModelScope.launch {
            try {
                portfolioRepository.executeTrade(stockName, quantity, price, type)
                _tradeResult.value = TradeResult.Success(
                    "Успешно ${if (type == TradeType.BUY) "куплено" else "продано"} $quantity акций $stockName"
                )
                triggerRefresh()
            } catch (e: Exception) {
                _tradeResult.value = TradeResult.Error(
                    "Ошибка при выполнении сделки: ${e.message}"
                )
            }
        }
    }

    fun clearTradeResult() {
        _tradeResult.value = null
    }

    fun getPortfolioMap(): Flow<Map<String, Int>> {
        return portfolioItems.map { items ->
            items.associate { it.stockName to it.quantity }
        }
    }

    private fun triggerRefresh() {
        _refreshTrigger.value++
    }

    fun getPortfolioItemsWithRefresh(): Flow<List<PortfolioItem>> = portfolioItems
    fun getTotalPortfolioValueWithRefresh(): Flow<Double> = totalPortfolioValue
}

sealed class TradeResult {
    data class Success(val message: String) : TradeResult()
    data class Error(val message: String) : TradeResult()
}