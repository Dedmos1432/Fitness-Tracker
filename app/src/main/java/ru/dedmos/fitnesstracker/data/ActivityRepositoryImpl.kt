package ru.dedmos.fitnesstracker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class ActivityRepositoryImpl @Inject constructor(
    private val activityDao: ActivityDao
) : ActivityRepository
{


    override  fun getAllActivity(): Flow<List<Activity>> {
        return  activityDao.getAllActivity().map{
            it.toEntity()
        }
    }

    override suspend fun getActivity(id: Int): Activity {
        return  activityDao.getActivity(id).toEntity()
    }

    override suspend fun addActivity(activity: Activity) {
        activityDao.addActivity(activity.toDbModel())
    }
}