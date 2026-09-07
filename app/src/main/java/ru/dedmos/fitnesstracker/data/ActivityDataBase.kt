package ru.dedmos.fitnesstracker.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters


@Database(
    entities = [ActivityDbModel::class, UserDbModel::class],
    version = 13,
    exportSchema = false
)
@TypeConverters(Converter::class)
abstract class ActivityDataBase : RoomDatabase() {

    abstract fun activityDao(): ActivityDao
    abstract fun userDao(): UserDao
}