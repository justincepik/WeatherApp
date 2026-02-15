package com.example.weatherapp.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun String.capitalizeFirst(): String =
    replaceFirstChar { if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString() }

fun epochToHourLabel(epochSeconds: Long): String {
    val df = SimpleDateFormat("h a", Locale.US)

    return df.format(
        Date(epochSeconds * 1000)
    )
        .replace(" ", "")
        .replace("AM", " AM")
        .replace("PM", " PM")
}

fun epochToDayShort(epochSeconds: Long): String {
    val df = SimpleDateFormat("EEE", Locale.US)
    return df.format((Date(epochSeconds * 1000)))
}

fun degreesToCardinal(deg: Int): String {
    val dirs = (listOf("N", "NE", "E", "SE", "S", "SW", "W", "NW"))
    val idx = ((deg % 360) / 45).coerceIn(0, 7)
    return dirs[idx]
}