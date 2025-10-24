package org.example.project.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "portfolio_items")
data class PortfolioItem(
    @PrimaryKey
    val stockName: String,
    val quantity: Int,
    val averagePrice: Double,
    val totalInvested: Double/*,
    @ColumnInfo(defaultValue = "0")
    val isFavorite: Boolean = false*/ /*,
    @ColumnInfo(defaultValue = "'2025-10-24'")
    val purchaseDate: String = "2025-10-24" */
)