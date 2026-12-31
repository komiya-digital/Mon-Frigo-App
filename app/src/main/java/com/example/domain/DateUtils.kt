package com.example.domain

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object DateUtils {
    private const val MILLIS_PER_DAY = 86_400_000L

    fun todayEpochDay(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return (cal.timeInMillis + cal.timeZone.getOffset(cal.timeInMillis)) / MILLIS_PER_DAY
    }

    fun epochDayToMillis(epochDay: Long): Long {
        val cal = Calendar.getInstance()
        val year = epochDayToCalendar(epochDay)
        cal.set(year.get(Calendar.YEAR), year.get(Calendar.MONTH), year.get(Calendar.DAY_OF_MONTH), 12, 0, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }

    fun millisToEpochDay(millis: Long): Long {
        val cal = Calendar.getInstance()
        cal.timeInMillis = millis
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return (cal.timeInMillis + cal.timeZone.getOffset(cal.timeInMillis)) / MILLIS_PER_DAY
    }

    fun daysUntil(expirationEpochDay: Long): Int {
        return (expirationEpochDay - todayEpochDay()).toInt()
    }

    fun epochDayToCalendar(epochDay: Long): Calendar {
        val cal = Calendar.getInstance(Locale.FRENCH)
        val utcMillis = epochDay * MILLIS_PER_DAY
        val tz = cal.timeZone
        val offset = tz.getOffset(utcMillis)
        cal.timeInMillis = utcMillis - offset + (MILLIS_PER_DAY / 2)
        return cal
    }

    fun formatShortDate(epochDay: Long): String {
        val sdf = SimpleDateFormat("d MMM", Locale.FRENCH)
        return sdf.format(epochDayToCalendar(epochDay).time)
    }

    fun formatDayLabel(epochDay: Long): String {
        val today = todayEpochDay()
        return when (epochDay - today) {
            0L -> "Auj."
            1L -> "Dem."
            else -> {
                val sdf = SimpleDateFormat("EEE", Locale.FRENCH)
                sdf.format(epochDayToCalendar(epochDay).time)
                    .replace(".", "")
                    .replaceFirstChar { it.uppercaseChar() }
            }
        }
    }

    fun formatDayNumber(epochDay: Long): String {
        return epochDayToCalendar(epochDay).get(Calendar.DAY_OF_MONTH).toString()
    }

    fun formatFullDayTitle(epochDay: Long): String {
        val today = todayEpochDay()
        val prefix = when (epochDay - today) {
            0L -> "Aujourd'hui"
            1L -> "Demain"
            else -> null
        }
        val sdf = SimpleDateFormat("EEEE d MMMM", Locale.FRENCH)
        val formatted = sdf.format(epochDayToCalendar(epochDay).time)
            .replaceFirstChar { it.uppercaseChar() }
        return if (prefix != null) "$prefix · $formatted" else formatted
    }
}
