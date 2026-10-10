package ru.dedmos.fitnesstracker.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import ru.dedmos.fitnesstracker.domain.Male

@Entity(
    tableName = "users",
    indices = [Index(value = ["login"], unique = true)]
)
data class UserDbModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val login: String,
    val name: String,
    val password: String,
    val male: Male
)
