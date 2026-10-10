package ru.dedmos.fitnesstracker.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import ru.dedmos.fitnesstracker.domain.ActivityType

@Entity(
    tableName = "activities",
    foreignKeys = [
        ForeignKey(
            entity = UserDbModel::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["userId"])]
)
data class ActivityDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int,
    val distant: Double,
    val timer: Long,
    val start: String,
    val finish: String,
    val type: ActivityType,
    val createdAt: Long,
    val comments: String = ""
)
