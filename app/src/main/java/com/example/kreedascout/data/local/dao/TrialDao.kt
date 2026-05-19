package com.example.kreedascout.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.kreedascout.data.local.entity.TrialEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrialDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrial(trial: TrialEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrials(trials: List<TrialEntity>)

    @Query("SELECT * FROM trials WHERE athleteId = :athleteId ORDER BY date DESC")
    fun getTrialsForAthlete(athleteId: Int): Flow<List<TrialEntity>>

    @Query("SELECT * FROM trials WHERE event = :event")
    fun getTrialsForEvent(event: String): Flow<List<TrialEntity>>
    
    @Query("SELECT * FROM trials")
    fun getAllTrials(): Flow<List<TrialEntity>>
}
