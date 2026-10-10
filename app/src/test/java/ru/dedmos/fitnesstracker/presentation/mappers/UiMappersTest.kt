package ru.dedmos.fitnesstracker.presentation.mappers

import org.junit.Assert.assertEquals
import org.junit.Test
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.domain.ActivityType
import ru.dedmos.fitnesstracker.domain.Male

class UiMappersTest {

    @Test
    fun `every activity type has a title`() {
        val titles = ActivityType.entries.map { it.titleRes() }

        assertEquals(titles.size, titles.distinct().size)
        assertEquals(
            listOf(R.string.activity_type_run, R.string.activity_type_bicycle),
            titles
        )
    }

    @Test
    fun `every activity type has an active title`() {
        assertEquals(
            listOf(R.string.activity_type_run_active, R.string.activity_type_bicycle_active),
            ActivityType.entries.map { it.activeTitleRes() }
        )
    }

    @Test
    fun `every gender has a title`() {
        assertEquals(
            listOf(R.string.gender_male, R.string.gender_female),
            Male.entries.map { it.titleRes() }
        )
    }
}
