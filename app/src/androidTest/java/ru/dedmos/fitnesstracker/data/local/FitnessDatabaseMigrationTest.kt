package ru.dedmos.fitnesstracker.data.local

import androidx.room.testing.MigrationTestHelper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FitnessDatabaseMigrationTest {

    private val databaseName = "migration-test.db"

    @get:Rule
    val helper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        FitnessDatabase::class.java
    )

    /**
     * Миграция 16 → 17 добавляет индекс по `activities.userId`.
     * Тест валидирует итоговую схему: если она разойдётся с `@Entity`, Room упадёт.
     */
    @Test
    fun migrate16To17_createsUserIdIndexAndKeepsData() {
        helper.createDatabase(databaseName, 16).apply {
            execSQL(
                "INSERT INTO users (id, login, name, password, male) " +
                    "VALUES (1, 'dedmos', 'Дед', 'secret', 'MAN')"
            )
            execSQL(
                "INSERT INTO activities " +
                    "(id, userId, distant, timer, start, finish, type, createdAt, comments) " +
                    "VALUES (1, 1, 5.0, 600, '10:00', '10:10', 'RUN', 1700000000000, '')"
            )
            close()
        }

        val migrated = helper.runMigrationsAndValidate(
            databaseName,
            17,
            true,
            FitnessDatabase.MIGRATION_16_17
        )

        migrated.query("SELECT COUNT(*) FROM activities").use { cursor ->
            cursor.moveToFirst()
            assertTrue("тренировка должна сохраниться", cursor.getInt(0) == 1)
        }
        migrated.query("SELECT login FROM users").use { cursor ->
            cursor.moveToFirst()
            assertTrue(cursor.getString(0) == "dedmos")
        }
        migrated.close()
    }
}
