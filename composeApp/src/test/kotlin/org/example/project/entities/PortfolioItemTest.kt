package org.example.project.entities

import org.junit.Test
import org.junit.Assert.*
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class PortfolioItemTest {

    @Test
    fun `portfolio item should have correct properties`() {
        val stockName = "SBER"
        val quantity = 10
        val averagePrice = 300.0
        val totalInvested = 3000.0

        val portfolioItem = PortfolioItem(
            stockName = stockName,
            quantity = quantity,
            averagePrice = averagePrice,
            totalInvested = totalInvested
        )

        assertEquals(stockName, portfolioItem.stockName)
        assertEquals(quantity, portfolioItem.quantity)
        assertEquals(averagePrice, portfolioItem.averagePrice, 0.001)
        assertEquals(totalInvested, portfolioItem.totalInvested, 0.001)
    }

    @Test
    fun `portfolio item with same properties should be equal`() {
        val item1 = PortfolioItem("SBER", 10, 300.0, 3000.0)
        val item2 = PortfolioItem("SBER", 10, 300.0, 3000.0)

        assertEquals(item1, item2)
        assertEquals(item1.hashCode(), item2.hashCode())
    }

    @Test
    fun `portfolio item with different properties should not be equal`() {
        val item1 = PortfolioItem("SBER", 10, 300.0, 3000.0)
        val item2 = PortfolioItem("GAZP", 10, 300.0, 3000.0)
        
        assertNotEquals(item1, item2)
    }
}