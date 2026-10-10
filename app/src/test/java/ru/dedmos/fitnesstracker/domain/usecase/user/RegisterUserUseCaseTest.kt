package ru.dedmos.fitnesstracker.domain.usecase.user

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.domain.User
import ru.dedmos.fitnesstracker.domain.UserRepository

class RegisterUserUseCaseTest {

    private val existing = User(1, "dedmos", "Дед", "secret", Male.MAN)

    @Test
    fun `registers user with free login`() = runTest {
        val repository = InMemoryUserRepository(listOf(existing))
        val useCase = RegisterUserUseCase(repository)

        val registered = useCase(User(0, "newbie", "Новичок", "123", Male.WOMAN))

        assertTrue(registered)
        assertEquals(2, repository.users.size)
    }

    @Test
    fun `rejects duplicated login`() = runTest {
        val repository = InMemoryUserRepository(listOf(existing))
        val useCase = RegisterUserUseCase(repository)

        val registered = useCase(User(0, "dedmos", "Клон", "123", Male.MAN))

        assertFalse(registered)
        assertEquals(1, repository.users.size)
    }
}

class InMemoryUserRepository(initial: List<User>) : UserRepository {

    val users = initial.toMutableList()

    override fun observeCurrentUser(): Flow<User?> = MutableStateFlow(users.firstOrNull())

    override suspend fun getUserById(id: Int): User? = users.firstOrNull { it.id == id }

    override suspend fun getUserByLogin(login: String): User? =
        users.firstOrNull { it.login == login }

    override suspend fun addUser(user: User) {
        users += user.copy(id = (users.maxOfOrNull { it.id } ?: 0) + 1)
    }

    override suspend fun updateLogin(login: String, userId: Int) {
        replace(userId) { it.copy(login = login) }
    }

    override suspend fun updateName(name: String, userId: Int) {
        replace(userId) { it.copy(name = name) }
    }

    override suspend fun updatePassword(password: String, userId: Int) {
        replace(userId) { it.copy(password = password) }
    }

    private fun replace(userId: Int, transform: (User) -> User) {
        val index = users.indexOfFirst { it.id == userId }
        if (index >= 0) users[index] = transform(users[index])
    }
}
