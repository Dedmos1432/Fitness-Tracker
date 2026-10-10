package ru.dedmos.fitnesstracker.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.data.local.dao.ActivityDao
import ru.dedmos.fitnesstracker.data.mapper.toDbModel
import ru.dedmos.fitnesstracker.data.mapper.toDomain
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import javax.inject.Inject

class ActivityRepositoryImpl @Inject constructor(
    private val activityDao: ActivityDao
) : ActivityRepository {

    override fun observeActivities(userId: Int): Flow<List<Activity>> =
        activityDao.observeActivities(userId).map { it.toDomain() }

    override suspend fun getActivity(id: Int): Activity? =
        activityDao.getActivity(id)?.toDomain()

    override suspend fun addActivity(activity: Activity) =
        activityDao.addActivity(activity.toDbModel())

    override suspend fun setComment(comment: String, activityId: Int) =
        activityDao.setComment(comment, activityId)
}
