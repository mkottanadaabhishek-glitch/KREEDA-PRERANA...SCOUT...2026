package com.example.kreedascout.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "trials",
    foreignKeys = [
        ForeignKey(
            entity = AthleteEntity::class,
            parentColumns = ["id"],
            childColumns = ["athleteId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("athleteId")]
)
data class TrialEntity(
    @PrimaryKey(autoGenerate = true) val trialId: Int = 0,
    val athleteId: Int,
    val event: String,
    val resultTimeSeconds: Float,
    val date: Long = System.currentTimeMillis()
)
