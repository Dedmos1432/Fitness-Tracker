package ru.dedmos.fitnesstracker.domain.usecase.session

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.domain.SessionRepository
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class LoginUseCaseTest {

    private val user = User(
        id = 1,
        login = "dedmos",
        name = "Дед",
        password = "secret",
        male = Male.MAN
    )

    @Test
    fun `logs in with correct credentials and stores session`() = runTest {
        val session = FakeSessionRepository()
        val useCase = LoginUseCase(FakeUserRepository(listOf(user)), session)

        val result = useCase("dedmos", "secret")

        assertEquals(LoginResult.Success(user), result)
        assertEquals("dedmos", session.currentLogin.value)
    }

    @Test
    fun `rejects unknown login`() = runTest {
        val session = FakeSessionRepository()
        val useCase = LoginUseCase(FakeUserRepository(listOf(user)), session)

        assertEquals(LoginResult.InvalidCredentials, useCase("nobody", "secret"))
        assertTrue(session.currentLogin.value == null)
    }

    @Test
    fun `rejects wrong password and keeps session empty`() = runTest {
        val session = FakeSessionRepository()
        val useCase = LoginUseCase(FakeUserRepository(listOf(user)), session)

        assertEquals(LoginResult.InvalidCredentials, useCase("dedmos", "wrong"))
        assertTrue(session.currentLogin.value == null)
    }
}

private class FakeUserRepository(private val users: List<User>) : UserRepository {
    override fun observeCurrentUser(): Flow<User?> = MutableStateFlow(null)
    override suspend fun getUserById(id: Int): User? = users.firstOrNull { it.id == id }
    override suspend fun getUserByLogin(login: String): User? =
        users.firstOrNull { it.login == login }

    override suspend fun addUser(user: User) = Unit
    override suspend fun updateLogin(login: String, userId: Int) = Unit
    override suspend fun updateName(name: String, userId: Int) = Unit
    override suspend fun updatePassword(password: String, userId: Int) = Unit
}

private class FakeSessionRepository : SessionRepository {
    override val currentLogin = MutableStateFlow<String?>(null)
    override suspend fun login(login: String) {
        currentLogin.value = login
    }

    override suspend fun logout() {
        currentLogin.value = null
    }
}
