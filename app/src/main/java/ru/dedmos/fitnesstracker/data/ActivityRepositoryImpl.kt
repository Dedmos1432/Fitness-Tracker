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




    override suspend fun addUser(user: User) {
        userDao.addUser(user.toEntity()).also {
            context.dataStore.edit {preferences ->
                preferences[DataStoreManager.LOGIN_KEY] = user.login
                preferences[DataStoreManager.PASSWORD_KEY] = user.password
            }

        }
    }


    override fun getCurrentUser() : Flow<User?> {
        return context.dataStore.data.map {
            userDao.getUserByLogin(it[DataStoreManager.LOGIN_KEY] ?: " ")?.toDbModel()
        }

    }

    override suspend fun logout(){
        context.dataStore.edit {preferences ->
            preferences[DataStoreManager.LOGIN_KEY] = ""
            preferences[DataStoreManager.PASSWORD_KEY] = ""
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
    ) {
        context.dataStore.edit {preferences ->
            preferences[DataStoreManager.LOGIN_KEY] = login
            preferences[DataStoreManager.PASSWORD_KEY] = password

        }
    }

    override suspend fun setLogin(login: String, id: Int) {
        userDao.setLogin(login,id)
    }

    override suspend fun setNickname(name: String, id: Int) {
        userDao.setNickname(name,id)
    }

    override suspend fun getAllLogins(): List<String> {
        return  userDao.getAllLogins()
    }

    override suspend fun setPassword(password: String, id: Int) {
        userDao.setPassword(password,id)
    }
}