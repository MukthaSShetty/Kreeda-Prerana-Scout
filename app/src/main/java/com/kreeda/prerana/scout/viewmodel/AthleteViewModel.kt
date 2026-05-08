package com.kreeda.prerana.scout.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.kreeda.prerana.scout.App
import com.kreeda.prerana.scout.data.local.AthleteEntity
import com.kreeda.prerana.scout.data.local.PerformanceEntity
import com.kreeda.prerana.scout.data.local.PerformanceDao
import com.kreeda.prerana.scout.repository.AthleteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AthleteViewModel(
    private val repository: AthleteRepository
) : ViewModel() {

    val athletes: StateFlow<List<AthleteEntity>> = repository
        .observeAthletes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )

    fun observeAthlete(id: Long): Flow<AthleteEntity?> = repository.observeAthlete(id)

    fun observePerformancesForAthlete(athleteId: Long): Flow<List<PerformanceEntity>> =
        repository.observePerformancesForAthlete(athleteId)

    fun observePerformancesForAthleteChronological(athleteId: Long): Flow<List<PerformanceEntity>> =
        repository.observePerformancesForAthleteChronological(athleteId)

    fun insertAthlete(athlete: AthleteEntity, onDone: (Long) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val id = repository.insertAthlete(athlete)
            withContext(Dispatchers.Main) {
                onDone(id)
            }
        }
    }

    fun insertAthletes(athletes: List<AthleteEntity>, onDone: (List<Long>) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val ids = repository.insertAthletes(athletes)
            withContext(Dispatchers.Main) {
                onDone(ids)
            }
        }
    }

    fun insertPerformance(performance: PerformanceEntity, onDone: (Long) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val id = repository.insertPerformance(performance)
            withContext(Dispatchers.Main) {
                onDone(id)
            }
        }
    }

    fun observeLeaderboard(): Flow<List<PerformanceDao.LeaderboardRow>> =
        repository.observeLeaderboard()
}

class AthleteViewModelFactory(
    private val app: App
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AthleteViewModel::class.java)) {
            val repo = AthleteRepository(app.database.athleteDao(), app.database.performanceDao())
            return AthleteViewModel(repo) as T
        }
        throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
    }
}
