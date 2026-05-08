package com.kreeda.prerana.scout

import android.app.Application
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.kreeda.prerana.scout.data.local.AppDatabase

class App : Application() {

    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "kreeda_scout.db"
        )
            .addMigrations(MIGRATION_1_2)
            .addMigrations(MIGRATION_2_3)
            .build()
    }

    private companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `performances` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `athleteId` INTEGER NOT NULL,
                        `timeMillis` INTEGER NOT NULL,
                        `distanceMeters` REAL,
                        `dateEpochDay` INTEGER NOT NULL,
                        FOREIGN KEY(`athleteId`) REFERENCES `athletes`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_performances_athleteId` ON `performances` (`athleteId`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_performances_dateEpochDay` ON `performances` (`dateEpochDay`)")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    ALTER TABLE `performances`
                    ADD COLUMN `badge` TEXT NOT NULL DEFAULT 'Needs Improvement'
                    """.trimIndent()
                )
            }
        }
    }
}
