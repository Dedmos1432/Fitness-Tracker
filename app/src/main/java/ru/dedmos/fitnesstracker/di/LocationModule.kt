package ru.dedmos.fitnesstracker.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import ru.dedmos.fitnesstracker.data.location.ActivityTrackerImpl
import ru.dedmos.fitnesstracker.domain.location.ActivityTracker

@Module
@InstallIn(SingletonComponent::class)
abstract class LocationModule {

    @Binds
    abstract fun bindActivityTracker(impl: ActivityTrackerImpl): ActivityTracker
}
