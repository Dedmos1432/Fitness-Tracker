package ru.dedmos.fitnesstracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "activities")
data class ActivityDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val distant: Long,
    val timer: Long,
    val start: Long,
    val finish: Long,
    val type: String,
    val createdAt: Long,
    val comments: List<String>
)