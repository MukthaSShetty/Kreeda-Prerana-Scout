package com.kreeda.prerana.scout.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PerformanceDao {

    data class LeaderboardRow(
        val athleteId: Long,
        val athleteName: String,
        val bestTimeMillis: Long,
        val bestBadge: String
    )

    @Query(
        """
        SELECT * FROM performances
        WHERE athleteId = :athleteId
        ORDER BY dateEpochDay DESC, id DESC
        """
    )
    fun observeForAthlete(athleteId: Long): Flow<List<PerformanceEntity>>

    @Query(
        """
        SELECT * FROM performances
        WHERE athleteId = :athleteId
        ORDER BY dateEpochDay ASC, id ASC
        """
    )
    fun observeForAthleteChronological(athleteId: Long): Flow<List<PerformanceEntity>>

    @Query(
        """
        SELECT
            a.id AS athleteId,
            a.name AS athleteName,
            b.bestTimeMillis AS bestTimeMillis,
            p.badge AS bestBadge
        FROM athletes a
        INNER JOIN (
            SELECT athleteId, MIN(timeMillis) AS bestTimeMillis
            FROM performances
            GROUP BY athleteId
        ) b ON b.athleteId = a.id
        INNER JOIN performances p
            ON p.athleteId = b.athleteId
            AND p.timeMillis = b.bestTimeMillis
        GROUP BY a.id, a.name, b.bestTimeMillis
        ORDER BY bestTimeMillis ASC, athleteName COLLATE NOCASE ASC
        """
    )
    fun observeLeaderboard(): Flow<List<LeaderboardRow>>

    @Insert
    suspend fun insert(performance: PerformanceEntity): Long
}

