package org.example.project.trade

import org.example.project.trade.components.TradeType
import org.junit.Test
import org.junit.Assert.*
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class TradeTypeTest {

    @Test
    fun `trade type should have BUY and SELL values`() {
        val buy = TradeType.BUY
        val sell = TradeType.SELL

        assertEquals(TradeType.BUY, buy)
        assertEquals(TradeType.SELL, sell)
        assertEquals(2, TradeType.entries.size)
    }

    @Test
    fun `trade type names should be correct`() {
        assertEquals("BUY", TradeType.BUY.name)
        assertEquals("SELL", TradeType.SELL.name)
    }
}