package ru.dedmos.fitnesstracker.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import ru.dedmos.fitnesstracker.domain.Male

@Entity(
    tableName = "users",
    foreignKeys =[
        ForeignKey(
            entity = ActivityDbModel::class,
            parentColumns =["id"],
            childColumns =["id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class UserDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val login: String,
    val name: String,
    val password: String,
    val male: Male,
    val active: Boolean = false
)
