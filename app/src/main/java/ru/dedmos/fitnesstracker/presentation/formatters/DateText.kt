package ru.dedmos.fitnesstracker.presentation.formatters

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import ru.dedmos.fitnesstracker.R
import ru.dedmos.fitnesstracker.utils.DateFormatter
import java.util.concurrent.TimeUnit

private val millisInHour = TimeUnit.HOURS.toMillis(1)
private val millisInDay = TimeUnit.DAYS.toMillis(1)

/** Человекочитаемая длительность: `1 час 20 минут`, `12 минут 30 секунд`. */
@Composable
fun durationText(seconds: Long): String {
    val hours = seconds / 3600
    val minutes = (seconds % 3600) / 60
    val remainingSeconds = seconds % 60

    return buildString {
        if (hours > 0) {
            append(pluralStringResource(R.plurals.duration_hours, hours.toInt(), hours.toInt()))
        }
        if (minutes > 0) {
            if (isNotEmpty()) append(" ")
            append(pluralStringResource(R.plurals.duration_minutes, minutes.toInt(), minutes.toInt()))
        }
        if (hours == 0L && minutes == 0L) {
            append(
                pluralStringResource(
                    R.plurals.duration_seconds,
                    remainingSeconds.toInt(),
                    remainingSeconds.toInt()
                )
            )
        }
    }
}

/** Относительная дата: «Только что», «3 ч назад», иначе полная дата со временем. */
@Composable
fun relativeDateText(timestamp: Long): String {
    val diff = System.currentTimeMillis() - timestamp
    return when {
        diff < millisInHour -> stringResource(R.string.activity_just_now)
        diff < millisInDay -> stringResource(
            R.string.activity_hours_ago,
            TimeUnit.MILLISECONDS.toHours(diff)
        )

        else -> DateFormatter.formatDateTime(timestamp)
    }
}
