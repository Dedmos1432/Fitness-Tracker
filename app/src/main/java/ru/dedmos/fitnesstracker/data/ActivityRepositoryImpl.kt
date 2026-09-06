package ru.dedmos.fitnesstracker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.presentation.ActivityType
import javax.inject.Inject

class ActivityRepositoryImpl @Inject constructor(
    private val activityDao: ActivityDao
) : ActivityRepository
{


    override  fun getAllActivity(): Flow<List<Activity>> {
        return  activityDao.getAllActivity().map{
            it.toEntity().apply {

            }
        }
    }






    override suspend fun getActivity(id: Int): Activity {
        return  activityDao.getActivity(id).toEntity()
    }

    override suspend fun addActivity(distant: Double,
                                     timer: Long,
                                     start: String,
                                     finish: String,
                                     createdAt: Long,
                                     type: ActivityType,
                                     comments: String) {
        val activity = Activity(0,distant,timer,start,finish,createdAt,type,comments)
        activityDao.addActivity(activity.toDbModel())
    }

    override suspend fun setComments(comments: String, id: Int) {
        activityDao.setComments(comments,id)
    }
}