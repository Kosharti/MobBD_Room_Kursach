package org.example.project.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import org.example.project.entities.PortfolioItem

@Dao
interface PortfolioDao {

    @Query("SELECT * FROM portfolio_items")
    fun getAllPortfolioItems(): Flow<List<PortfolioItem>>

    @Query("SELECT * FROM portfolio_items WHERE stockName = :stockName")
    suspend fun getPortfolioItem(stockName: String): PortfolioItem?

    @Query("SELECT COALESCE(SUM(totalInvested), 0.0) FROM portfolio_items")
    fun getTotalPortfolioValue(): Flow<Double>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdatePortfolioItem(item: PortfolioItem)

    @Update
    suspend fun updatePortfolioItem(item: PortfolioItem)

    @Delete
    suspend fun deletePortfolioItem(item: PortfolioItem)

    @Query("DELETE FROM portfolio_items WHERE stockName = :stockName")
    suspend fun deletePortfolioItemByStockName(stockName: String)

    @Query("SELECT COALESCE(SUM(quantity), 0) FROM portfolio_items WHERE stockName = :stockName")
    suspend fun getStockQuantity(stockName: String): Int
}