package ru.dedmos.fitnesstracker.di

import android.content.Context
import androidx.room.Room
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ru.dedmos.fitnesstracker.data.ActivityDao
import ru.dedmos.fitnesstracker.data.ActivityDataBase
import ru.dedmos.fitnesstracker.data.ActivityRepositoryImpl
import ru.dedmos.fitnesstracker.data.SettingsRepositoryImpl
import ru.dedmos.fitnesstracker.data.UserDao
import ru.dedmos.fitnesstracker.data.UserDataBase
import ru.dedmos.fitnesstracker.data.UserRepositoryImpl
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.domain.SettingsRepository
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
interface DataModule {

    @Singleton
    @Binds
    fun bindActivityRepo(
        imp: ActivityRepositoryImpl
    ): ActivityRepository

    @Singleton
    @Binds
    fun bindUserRepo(
        imp: UserRepositoryImpl
    ): UserRepository


    @Singleton
    @Binds
    fun bindSettingsRepo(
        imp: SettingsRepositoryImpl
    ): SettingsRepository



    companion object{

        @Singleton
        @Provides
        fun provideUserDataBase(
            @ApplicationContext context: Context
        ): UserDataBase{
            return Room.databaseBuilder(
                context = context,
                klass = UserDataBase::class.java,
                name = "user.db"
            ).fallbackToDestructiveMigration(dropAllTables = true).build()

        }
        @Singleton
        @Provides
        fun provideDataBase(
            @ApplicationContext context: Context
        ):ActivityDataBase {
            return Room.databaseBuilder(
                context =  context,
                klass = ActivityDataBase::class.java,
                name = "activity.db"
            ).fallbackToDestructiveMigration(dropAllTables = true).build()

        }

        @Singleton
        @Provides
        fun provideDao(activityDataBase: ActivityDataBase) : ActivityDao{
            return  activityDataBase.activityDao()

        }

        @Singleton
        @Provides
        fun provideUserDao(userDataBase: UserDataBase): UserDao{
            return userDataBase.getDao()
        }

    }

}

