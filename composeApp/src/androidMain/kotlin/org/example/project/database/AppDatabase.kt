package org.example.project.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import org.example.project.MainActivity
import org.example.project.dao.PortfolioDao
import org.example.project.entities.PortfolioItem

@Database(
    entities = [PortfolioItem::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: MainActivity): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "dream_diary_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}