package org.example.project.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "portfolio_items")
data class PortfolioItem(
    @PrimaryKey
    val stockName: String,
    val quantity: Int,
    val averagePrice: Double,
    val totalInvested: Double
)