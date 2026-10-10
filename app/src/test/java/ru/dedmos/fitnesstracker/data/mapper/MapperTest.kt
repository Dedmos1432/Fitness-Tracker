package ru.dedmos.fitnesstracker.data.mapper

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.dedmos.fitnesstracker.data.local.entity.ActivityDbModel
import ru.dedmos.fitnesstracker.data.local.entity.UserDbModel
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.domain.Male

class MapperTest {

    private val activityDb = ActivityDbModel(
        id = 7,
        userId = 3,
        distant = 5.25,
        timer = 3725,
        start = "10:00",
        finish = "11:02",
        type = ActivityType.RUN,
        createdAt = 1_700_000_000_000,
        comments = "легко"
    )

    private val userDb = UserDbModel(
        id = 3,
        login = "dedmos",
        name = "Дед",
        password = "secret",
        male = Male.MAN
    )

    @Test
    fun `activity round trip keeps all fields`() {
        val domain = activityDb.toDomain()
        val back = domain.toDbModel()

        assertEquals(activityDb, back)
    }

    @Test
    fun `activity maps fields to domain`() {
        val domain = activityDb.toDomain()

        assertEquals(7, domain.id)
        assertEquals(3, domain.userId)
        assertEquals(5.25, domain.distant, 0.0)
        assertEquals(3725L, domain.timer)
        assertEquals("10:00", domain.start)
        assertEquals("11:02", domain.finish)
        assertEquals(ActivityType.RUN, domain.type)
        assertEquals("легко", domain.comments)
    }

    @Test
    fun `activity list maps every item`() {
        val list = listOf(activityDb, activityDb.copy(id = 8))

        val domain = list.toDomain()

        assertEquals(listOf(7, 8), domain.map { it.id })
    }

    @Test
    fun `user round trip keeps all fields`() {
        val domain = userDb.toDomain()
        val back = domain.toDbModel()

        assertEquals(userDb, back)
        assertEquals(Male.MAN, domain.male)
    }
}
