package ru.dedmos.fitnesstracker.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.dedmos.fitnesstracker.data.local.dao.UserDao
import ru.dedmos.fitnesstracker.data.mapper.toDbModel
import ru.dedmos.fitnesstracker.data.mapper.toDomain
import ru.dedmos.fitnesstracker.domain.SessionRepository
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val sessionRepository: SessionRepository
) : UserRepository {

    override fun observeCurrentUser(): Flow<User?> =
        sessionRepository.currentLogin.map { login ->
            login?.takeIf { it.isNotBlank() }?.let { userDao.getUserByLogin(it)?.toDomain() }
        }

    override suspend fun getUserById(id: Int): User? = userDao.getUserById(id)?.toDomain()

    override suspend fun getUserByLogin(login: String): User? =
        userDao.getUserByLogin(login)?.toDomain()

    override suspend fun addUser(user: User) = userDao.addUser(user.toDbModel())

    override suspend fun updateLogin(login: String, userId: Int) = userDao.updateLogin(login, userId)

    override suspend fun updateName(name: String, userId: Int) = userDao.updateName(name, userId)

    override suspend fun updatePassword(password: String, userId: Int) =
        userDao.updatePassword(password, userId)
}
