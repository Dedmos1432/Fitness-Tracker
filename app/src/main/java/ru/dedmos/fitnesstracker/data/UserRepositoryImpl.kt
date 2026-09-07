package ru.dedmos.fitnesstracker.data

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val dao: UserDao,
    @ApplicationContext private val context: Context
) : UserRepository {

    private val loginKey = stringPreferencesKey("login")

    private val passwordKey = stringPreferencesKey("password")


    override suspend fun addUser(user: User) {
        dao.addUser(user.toEntity()).also {
            context.dataStore.edit {preferences ->
                preferences[loginKey] = user.login
                preferences[passwordKey] = user.password
            }

        }
    }


     override fun getCurrentUser() : Flow<User?> {
        return context.dataStore.data.map {
            dao.getUserByLogin(it[loginKey] ?: " ")?.toDbModel()
        }

    }

    override suspend fun logout(){
        context.dataStore.edit {preferences ->
            preferences[loginKey] = ""
            preferences[passwordKey] = ""
        }

    }
    override suspend fun getUserById(id: Int): User {
        return dao.getUserById(id).toDbModel()
    }

    override suspend fun getUserByLogin(login: String): User? {
        return dao.getUserByLogin(login)?.toDbModel()
    }
    override suspend fun login(
        login: String,
        password: String
    ): User? {
        return dao.login(login,password)?.toDbModel().also {
            context.dataStore.edit {preferences ->
                preferences[loginKey] = login
                preferences[passwordKey] = password
            }
        }
    }
}