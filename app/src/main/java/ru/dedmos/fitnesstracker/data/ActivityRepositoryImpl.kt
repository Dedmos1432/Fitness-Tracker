package ru.dedmos.fitnesstracker.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.domain.Activity
import ru.dedmos.fitnesstracker.domain.ActivityRepository
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.presentation.ActivityType
import javax.inject.Inject

class ActivityRepositoryImpl @Inject constructor(
    private val activityDao: ActivityDao,
    private val userDao: UserDao,
    @ApplicationContext private val context: Context
) : ActivityRepository
{


    override  fun getAllActivity(userId: Int): Flow<List<Activity>> {
        return  activityDao.getAllActivity(userId).map{
            it.toEntity().apply {

            }
        }
    }

    override suspend fun getActivity(id: Int): Activity {
        return  activityDao.getActivity(id).toEntity()
    }

    override suspend fun addActivity(
                                    userId: Int,
                                    distant: Double,
                                     timer: Long,
                                     start: String,
                                     finish: String,
                                     createdAt: Long,
                                     type: ActivityType,
                                     comments: String) {
        val activity = Activity(userId,0,distant,timer,start,finish,createdAt,type,comments)
        activityDao.addActivity(activity.toDbModel())
    }

    override suspend fun setComments(comments: String, id: Int) {
        activityDao.setComments(comments,id)
    }

    private val loginKey = stringPreferencesKey("login")

    private val passwordKey = stringPreferencesKey("password")


    override suspend fun addUser(user: User) {
        userDao.addUser(user.toEntity()).also {
            context.dataStore.edit {preferences ->
                preferences[loginKey] = user.login
                preferences[passwordKey] = user.password
            }

        }
    }


    override fun getCurrentUser() : Flow<User?> {
        return context.dataStore.data.map {
            userDao.getUserByLogin(it[loginKey] ?: " ")?.toDbModel()
        }

    }

    override suspend fun logout(){
        context.dataStore.edit {preferences ->
            preferences[loginKey] = ""
            preferences[passwordKey] = ""
        }

    }
    override suspend fun getUserById(id: Int): User {
        return userDao.getUserById(id).toDbModel()
    }

    override suspend fun getUserByLogin(login: String): User? {
        return userDao.getUserByLogin(login)?.toDbModel()
    }
    override suspend fun login(
        login: String,
        password: String
    ): User? {
        return userDao.login(login,password)?.toDbModel().also {
            context.dataStore.edit {preferences ->
                preferences[loginKey] = login
                preferences[passwordKey] = password
            }
        }
    }
}