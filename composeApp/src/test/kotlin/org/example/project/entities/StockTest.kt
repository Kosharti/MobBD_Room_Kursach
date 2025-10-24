package org.example.project.entities

import org.example.project.Stock
import org.example.project.StockInfoData
import org.junit.Test
import org.junit.Assert.*
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class StockTest {

    @Test
    fun `stock should have correct properties`() {
        val infoData = StockInfoData(
            buyPercentage = 75,
            sellPercentage = 9,
            spotPercentage = 10,
            holdPercentage = 11,
            buyPrice = "2200₽ (2.8%)",
            sellPrice = "739₽ (0.9%)",
            spotPrice = "362.45₽",
            holdPrice = "232.87₽"
        )

        val stock = Stock(
            id = 1,
            iconRes = 123,
            name = "МТС",
            stockName = "MTSS",
            price = 228.45,
            growthPercentage = 5.45,
            infoData = infoData
        )

        assertEquals(1, stock.id)
        assertEquals("МТС", stock.name)
        assertEquals("MTSS", stock.stockName)
        assertEquals(228.45, stock.price, 0.001)
        assertEquals(5.45, stock.growthPercentage, 0.001)
        assertEquals(infoData, stock.infoData)
    }

    @Test
    fun `positive growth percentage should indicate growth`() {
        val stock = Stock(
            id = 1,
            iconRes = 123,
            name = "Test",
            stockName = "TEST",
            price = 100.0,
            growthPercentage = 5.0,
            infoData = createTestInfoData()
        )

        assertTrue(stock.growthPercentage > 0)
    }

    @Test
    fun `negative growth percentage should indicate decline`() {
        val stock = Stock(
            id = 1,
            iconRes = 123,
            name = "Test",
            stockName = "TEST",
            price = 100.0,
            growthPercentage = -5.0,
            infoData = createTestInfoData()
        )

        assertTrue(stock.growthPercentage < 0)
    }

    private fun createTestInfoData(): StockInfoData {
        return StockInfoData(
            buyPercentage = 50,
            sellPercentage = 25,
            spotPercentage = 15,
            holdPercentage = 10,
            buyPrice = "100₽",
            sellPrice = "50₽",
            spotPrice = "75₽",
            holdPrice = "60₽"
        )
    }
}