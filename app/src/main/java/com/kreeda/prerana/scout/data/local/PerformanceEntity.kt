package com.kreeda.prerana.scout.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "performances",
    foreignKeys = [
        ForeignKey(
            entity = AthleteEntity::class,
            parentColumns = ["id"],
            childColumns = ["athleteId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["athleteId"]),
        Index(value = ["dateEpochDay"])
    ]
)
data class PerformanceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val athleteId: Long,
    val timeMillis: Long,
    val distanceMeters: Double?,
    val dateEpochDay: Long,
    val badge: String
)

