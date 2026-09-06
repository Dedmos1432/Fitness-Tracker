package ru.dedmos.fitnesstracker.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters


@Database(
    entities = [ActivityDbModel::class],
    version = 11,
    exportSchema = false
)
@TypeConverters(Converter::class)
abstract class ActivityDataBase : RoomDatabase() {

    abstract fun activityDao(): ActivityDao
}