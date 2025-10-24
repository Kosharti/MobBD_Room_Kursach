package org.example.project.database

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import org.example.project.MainActivity
import org.example.project.dao.PortfolioDao
import org.example.project.entities.PortfolioItem

@Database(
    entities = [PortfolioItem::class],
    version = 1,
    //version = 2,
    //version = 3,
    exportSchema = true/*,
    autoMigrations = [
        AutoMigration(from = 1, to = 2)
    ]
    */
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /*

         private val MIGRATION_2_3: Migration = object : Migration(2, 3) {
             override fun migrate(database: SupportSQLiteDatabase) {
                 database.execSQL("ALTER TABLE portfolio_items ADD COLUMN purchaseDate TEXT NOT NULL DEFAULT '2025-10-24'")
             }
         }

        */

        fun getDatabase(context: MainActivity): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "dream_diary_database"
                )
                // .fallbackToDestructiveMigration()
                // .addMigrations(MIGRATION_2_3)
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}