package ru.dedmos.fitnesstracker.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

object DateFormatter {

    private val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())

    private val millisInHour = TimeUnit.HOURS.toMillis(1)
    private val millisInDay = TimeUnit.DAYS.toMillis(1)

    fun formatCurrentDate(millis: Long): String = timeFormat.format(Date(millis))

    fun formatDateToString(timestamp: Long): String {
        val diff = System.currentTimeMillis() - timestamp
        return when {
            diff < millisInHour -> "Только что"
            diff < millisInDay -> "${TimeUnit.MILLISECONDS.toHours(diff)} ч назад"
            else -> dateFormat.format(Date(timestamp))
        }
    }

    /** Длительность в формате `1 ч 20 мин` / `12 мин 30 с`. */
    fun formatSecToMinAndHour(seconds: Long): String {
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val remainingSeconds = seconds % 60

        return buildString {
            if (hours > 0) append("$hours ${hours.plural("час", "часа", "часов")}")
            if (minutes > 0) {
                if (isNotEmpty()) append(" ")
                append("$minutes ${minutes.plural("минута", "минуты", "минут")}")
            }
            if (hours == 0L && minutes == 0L) {
                append("$remainingSeconds ${remainingSeconds.plural("секунда", "секунды", "секунд")}")
            }
        }
    }

    /** Длительность в формате `01:20:35` — для таймера на экране записи. */
    fun formatDuration(seconds: Long): String = String.format(
        Locale.ROOT,
        "%02d:%02d:%02d",
        seconds / 3600,
        (seconds % 3600) / 60,
        seconds % 60
    )

    private fun Long.plural(one: String, few: String, many: String): String = when {
        this % 100 in 11..19 -> many
        this % 10 == 1L -> one
        this % 10 in 2..4 -> few
        else -> many
    }
}
