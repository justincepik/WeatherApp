package com.example.weatherapp.domain.model

data class HourlyForecast(
    val label: String,
    val icon: String,
    val temp: Int,
    val isNow: Boolean = false
)

data class DailyForecast(
    val dayLabel: String,
    val icon: String,
    val min: Int,
    val max: Int
)
