package com.kreeda.prerana.scout.repository

import com.kreeda.prerana.scout.data.local.AthleteDao
import com.kreeda.prerana.scout.data.local.AthleteEntity
import com.kreeda.prerana.scout.data.local.PerformanceDao
import com.kreeda.prerana.scout.data.local.PerformanceEntity
import kotlinx.coroutines.flow.Flow

class AthleteRepository(
    private val athleteDao: AthleteDao,
    private val performanceDao: PerformanceDao
) {

    fun observeAthletes(): Flow<List<AthleteEntity>> = athleteDao.observeAll()

    fun observeAthlete(id: Long): Flow<AthleteEntity?> = athleteDao.observeById(id)

    suspend fun insertAthlete(athlete: AthleteEntity): Long = athleteDao.insert(athlete)

    suspend fun insertAthletes(athletes: List<AthleteEntity>): List<Long> = athleteDao.insertAll(athletes)

    fun observePerformancesForAthlete(athleteId: Long): Flow<List<PerformanceEntity>> =
        performanceDao.observeForAthlete(athleteId)

    fun observePerformancesForAthleteChronological(athleteId: Long): Flow<List<PerformanceEntity>> =
        performanceDao.observeForAthleteChronological(athleteId)

    suspend fun insertPerformance(performance: PerformanceEntity): Long =
        performanceDao.insert(performance)

    fun observeLeaderboard(): Flow<List<PerformanceDao.LeaderboardRow>> =
        performanceDao.observeLeaderboard()
}
