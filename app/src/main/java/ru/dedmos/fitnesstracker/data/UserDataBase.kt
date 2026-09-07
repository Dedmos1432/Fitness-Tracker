package ru.dedmos.fitnesstracker.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [UserDbModel::class],
    exportSchema = false,
    version = 2
)

abstract class UserDataBase: RoomDatabase() {

    abstract fun getDao() : UserDao
}