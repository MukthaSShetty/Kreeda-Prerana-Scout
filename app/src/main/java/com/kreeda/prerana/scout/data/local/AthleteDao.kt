package com.kreeda.prerana.scout.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AthleteDao {

    @Query("SELECT * FROM athletes ORDER BY name COLLATE NOCASE ASC")
    fun observeAll(): Flow<List<AthleteEntity>>

    @Query("SELECT * FROM athletes WHERE id = :id LIMIT 1")
    fun observeById(id: Long): Flow<AthleteEntity?>

    @Insert
    suspend fun insert(athlete: AthleteEntity): Long

    @Insert
    suspend fun insertAll(athletes: List<AthleteEntity>): List<Long>
}
