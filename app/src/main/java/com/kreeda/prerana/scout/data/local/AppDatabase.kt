package com.kreeda.prerana.scout.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [AthleteEntity::class, PerformanceEntity::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun athleteDao(): AthleteDao
    abstract fun performanceDao(): PerformanceDao
}
