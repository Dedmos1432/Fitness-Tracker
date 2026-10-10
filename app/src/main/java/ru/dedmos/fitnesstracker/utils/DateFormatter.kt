package ru.dedmos.fitnesstracker.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateFormatter {

    private var cachedLocale: Locale? = null
    private var timeFormat: SimpleDateFormat? = null
    private var dateTimeFormat: SimpleDateFormat? = null

    /**
     * `SimpleDateFormat` не потокобезопасен, а локаль может измениться на ходу
     * (пользователь переключил язык в настройках) — поэтому кэш пересоздаётся при смене локали.
     */
    private fun formatters(): Pair<SimpleDateFormat, SimpleDateFormat> {
        val locale = Locale.getDefault()
        if (cachedLocale != locale || timeFormat == null || dateTimeFormat == null) {
            cachedLocale = locale
            timeFormat = SimpleDateFormat("HH:mm", locale)
            dateTimeFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", locale)
        }
        return timeFormat!! to dateTimeFormat!!
    }

    fun formatCurrentDate(millis: Long): String = formatters().first.format(Date(millis))

    fun formatDateTime(millis: Long): String = formatters().second.format(Date(millis))

    /** Длительность в формате `01:20:35` — для таймера на экране записи. */
    fun formatDuration(seconds: Long): String = String.format(
        Locale.ROOT,
        "%02d:%02d:%02d",
        seconds / 3600,
        (seconds % 3600) / 60,
        seconds % 60
    )
}
