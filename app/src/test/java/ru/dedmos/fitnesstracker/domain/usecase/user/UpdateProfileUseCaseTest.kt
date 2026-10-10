package ru.dedmos.fitnesstracker.domain.usecase.user

import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import ru.dedmos.fitnesstracker.domain.Male
import ru.dedmos.fitnesstracker.domain.User

class UpdateProfileUseCaseTest {

    private val me = User(1, "dedmos", "Дед", "secret", Male.MAN)
    private val other = User(2, "vasya", "Вася", "secret", Male.MAN)

    @Test
    fun `updates login and name when login is free`() = runTest {
        val repository = InMemoryUserRepository(listOf(me, other))
        val useCase = UpdateProfileUseCase(repository)

        val result = useCase(me.id, "dedmos_new", "Дед 2")

        assertEquals(UpdateProfileResult.Success, result)
        assertEquals("dedmos_new", repository.users.first { it.id == me.id }.login)
        assertEquals("Дед 2", repository.users.first { it.id == me.id }.name)
    }

    @Test
    fun `allows keeping own login`() = runTest {
        val repository = InMemoryUserRepository(listOf(me, other))
        val useCase = UpdateProfileUseCase(repository)

        val result = useCase(me.id, "dedmos", "Дед 3")

        assertEquals(UpdateProfileResult.Success, result)
        assertEquals("Дед 3", repository.users.first { it.id == me.id }.name)
    }

    @Test
    fun `rejects login taken by another user and changes nothing`() = runTest {
        val repository = InMemoryUserRepository(listOf(me, other))
        val useCase = UpdateProfileUseCase(repository)

        val result = useCase(me.id, "vasya", "Дед 4")

        assertEquals(UpdateProfileResult.LoginTaken, result)
        assertEquals("dedmos", repository.users.first { it.id == me.id }.login)
        assertEquals("Дед", repository.users.first { it.id == me.id }.name)
    }
}
