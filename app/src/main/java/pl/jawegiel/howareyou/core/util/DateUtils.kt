package pl.jawegiel.howareyou.core.util

import org.threeten.bp.Instant
import org.threeten.bp.ZoneId
import org.threeten.bp.format.DateTimeFormatter
import java.util.Locale

fun Long.toFormattedDateTime(): String {
    val instant = Instant.ofEpochMilli(this)
    val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy, HH:mm", Locale.getDefault())
        .withZone(ZoneId.systemDefault())
    return formatter.format(instant)
}