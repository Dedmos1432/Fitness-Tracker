package ru.dedmos.fitnesstracker.domain.usecase.user

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.domain.User

class ChangePasswordUseCaseTest {

    private val user = User(1, "dedmos", "Дед", "old_pass", Male.MAN)

    @Test
    fun `changes password when old password is correct`() = runTest {
        val repository = InMemoryUserRepository(listOf(user))
        val useCase = ChangePasswordUseCase(repository)

        val result = useCase(user.id, "old_pass", "new_pass", "new_pass")

        assertEquals(ChangePasswordResult.Success, result)
        assertEquals("new_pass", repository.users.single().password)
    }

    @Test
    fun `rejects wrong old password`() = runTest {
        val repository = InMemoryUserRepository(listOf(user))
        val useCase = ChangePasswordUseCase(repository)

        val result = useCase(user.id, "wrong", "new_pass", "new_pass")

        assertEquals(ChangePasswordResult.WrongOldPassword, result)
        assertEquals("old_pass", repository.users.single().password)
    }

    @Test
    fun `rejects mismatched confirmation before touching repository`() = runTest {
        val repository = InMemoryUserRepository(listOf(user))
        val useCase = ChangePasswordUseCase(repository)

        val result = useCase(user.id, "old_pass", "new_pass", "another_pass")

        assertEquals(ChangePasswordResult.PasswordsMismatch, result)
        assertEquals("old_pass", repository.users.single().password)
    }

    @Test
    fun `rejects unknown user`() = runTest {
        val repository = InMemoryUserRepository(listOf(user))
        val useCase = ChangePasswordUseCase(repository)

        assertEquals(
            ChangePasswordResult.WrongOldPassword,
            useCase(999, "old_pass", "new_pass", "new_pass")
        )
    }
}
