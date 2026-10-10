package ru.dedmos.fitnesstracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import ru.dedmos.fitnesstracker.data.local.dao.ActivityDao
import ru.dedmos.fitnesstracker.data.local.dao.UserDao
import ru.dedmos.fitnesstracker.data.local.entity.ActivityDbModel
import ru.dedmos.fitnesstracker.data.local.entity.UserDbModel

@Database(
    entities = [ActivityDbModel::class, UserDbModel::class],
    version = 17,
    exportSchema = true
)
abstract class FitnessDatabase : RoomDatabase() {

    abstract fun activityDao(): ActivityDao
    abstract fun userDao(): UserDao

    companion object {

        val MIGRATION_16_17 = object : Migration(16, 17) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_activities_userId` " +
                        "ON `activities` (`userId`)"
                )
            }
        }
    }
}
