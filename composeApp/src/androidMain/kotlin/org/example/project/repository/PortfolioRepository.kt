package org.example.project.repository

import kotlinx.coroutines.flow.Flow
import org.example.project.dao.PortfolioDao
import org.example.project.entities.PortfolioItem
import org.example.project.trade.components.TradeType
import java.math.BigDecimal
import java.math.RoundingMode

class PortfolioRepository(
    private val portfolioDao: PortfolioDao
) {

    fun getAllPortfolioItems(): Flow<List<PortfolioItem>> = portfolioDao.getAllPortfolioItems()

    suspend fun getPortfolioItem(stockName: String): PortfolioItem? =
        portfolioDao.getPortfolioItem(stockName)

    fun getTotalPortfolioValue(): Flow<Double> = portfolioDao.getTotalPortfolioValue()

    suspend fun getStockQuantity(stockName: String): Int =
        portfolioDao.getStockQuantity(stockName)

    private fun roundMoney(value: Double): Double {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_UP).toDouble()
    }

    suspend fun executeTrade(
        stockName: String,
        quantity: Int,
        price: Double,
        type: TradeType
    ) {
        when (type) {
            TradeType.BUY -> {
                executeBuy(stockName, quantity, price)
            }
            TradeType.SELL -> {
                executeSell(stockName, quantity, price)
            }
        }
    }

    private suspend fun executeBuy(
        stockName: String,
        quantity: Int,
        price: Double
    ) {
        val totalAmount = roundMoney(quantity * price)
        val currentItem = portfolioDao.getPortfolioItem(stockName)

        if (currentItem != null) {
            val newQuantity = currentItem.quantity + quantity
            val newTotalInvested = roundMoney(currentItem.totalInvested + totalAmount)
            val newAveragePrice = roundMoney(newTotalInvested / newQuantity)

            portfolioDao.insertOrUpdatePortfolioItem(
                currentItem.copy(
                    quantity = newQuantity,
                    averagePrice = newAveragePrice,
                    totalInvested = newTotalInvested
                )
            )
        } else {
            portfolioDao.insertOrUpdatePortfolioItem(
                PortfolioItem(
                    stockName = stockName,
                    quantity = quantity,
                    averagePrice = roundMoney(price),
                    totalInvested = totalAmount
                )
            )
        }
    }

    private suspend fun executeSell(
        stockName: String,
        quantity: Int,
        price: Double
    ) {
        val currentItem = portfolioDao.getPortfolioItem(stockName)

        if (currentItem != null && currentItem.quantity >= quantity) {
            val newQuantity = currentItem.quantity - quantity

            if (newQuantity > 0) {
                val soldProportion = quantity.toDouble() / currentItem.quantity.toDouble()
                val soldAmount = roundMoney(currentItem.totalInvested * soldProportion)
                val newTotalInvested = roundMoney(currentItem.totalInvested - soldAmount)

                portfolioDao.insertOrUpdatePortfolioItem(
                    currentItem.copy(
                        quantity = newQuantity,
                        totalInvested = newTotalInvested
                    )
                )
            } else {
                portfolioDao.deletePortfolioItem(currentItem)
            }
        }
    }
}