package ru.dedmos.fitnesstracker.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ru.dedmos.fitnesstracker.data.local.FitnessDatabase
import ru.dedmos.fitnesstracker.data.local.dao.ActivityDao
import ru.dedmos.fitnesstracker.data.local.dao.UserDao
import ru.dedmos.fitnesstracker.data.local.dataStore
import ru.dedmos.fitnesstracker.data.repository.ActivityRepositoryImpl
import ru.dedmos.fitnesstracker.data.repository.SessionRepositoryImpl
import ru.dedmos.fitnesstracker.data.repository.UserRepositoryImpl
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.domain.SessionRepository
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    abstract fun bindActivityRepository(impl: ActivityRepositoryImpl): ActivityRepository

    @Binds
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    abstract fun bindSessionRepository(impl: SessionRepositoryImpl): SessionRepository

    companion object {

        @Provides
        @Singleton
        fun provideDatabase(@ApplicationContext context: Context): FitnessDatabase =
            Room.databaseBuilder(context, FitnessDatabase::class.java, DATABASE_NAME)
                .addMigrations(FitnessDatabase.MIGRATION_16_17)
                .build()

        @Provides
        fun provideActivityDao(database: FitnessDatabase): ActivityDao = database.activityDao()

        @Provides
        fun provideUserDao(database: FitnessDatabase): UserDao = database.userDao()

        @Provides
        @Singleton
        fun providePreferencesDataStore(
            @ApplicationContext context: Context
        ): DataStore<Preferences> = context.dataStore

            private const val DATABASE_NAME = "activity.db"
    }
}