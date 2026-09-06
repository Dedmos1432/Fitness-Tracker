package ru.dedmos.fitnesstracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import ru.dedmos.fitnesstracker.presentation.ActivityType


@Entity(tableName = "activities")
data class ActivityDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val distant: Double,
    val timer: Long,
    val start: String,
    val finish: String,
    val type: ActivityType,
    val createdAt: Long,
    val comments: String
)