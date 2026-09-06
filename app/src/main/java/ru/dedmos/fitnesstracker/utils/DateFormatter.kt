package ru.dedmos.fitnesstracker.utils

import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.concurrent.TimeUnit


object DateFormatter {
    private val millisInHour = TimeUnit.HOURS.toMillis(1)
    private val millisInDay = TimeUnit.DAYS.toMillis(1)
    private val formater =SimpleDateFormat("HH:mm", Locale.getDefault())

    fun formatCurrentDate(currentMils: Long): String{
        return formater.format(currentMils)
    }

    fun formatSecToMinAndHour(seconds: Long) : String{
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60

        return buildString {
            if (hours > 0) {
                append("$hours ${hours.plural("час", "часа", "часов")}")
            }
            if (minutes > 0) {
                if (isNotEmpty()) append(" ")
                append("$minutes ${minutes.plural("минута", "минуты", "минут")}")
            }
        }





    }

    private fun Long.plural(
        one: String,
        few: String,
        many: String
    ): String {
        return when {
            this % 100 in 11..19 -> many
            this % 10 == 1L -> one
            this % 10 in 2..4 -> few
            else -> many
        }
    }


    fun formatDateToString(timestamp: Long): String{
        val now = System.currentTimeMillis()
        val diff = now - timestamp


        return when{
            diff < millisInHour ->"Только что"
            diff < millisInDay ->{
                val hours = TimeUnit.MILLISECONDS.toHours(diff)
                "$hours h ago"
            }
            else -> {
                formater.format(timestamp)
            }
        }


    }
}