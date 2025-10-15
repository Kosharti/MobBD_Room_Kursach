package org.example.project

data class Stock(
    val id: Int,
    val iconRes: Int,
    val name: String,
    val stockName: String,
    val price: Double,
    val growthPercentage: Double,
    val infoData: StockInfoData
)

data class StockInfoData(
    val buyPercentage: Int,
    val sellPercentage: Int,
    val spotPercentage: Int,
    val holdPercentage: Int,
    val buyPrice: String,
    val sellPrice: String,
    val spotPrice: String,
    val holdPrice: String
)