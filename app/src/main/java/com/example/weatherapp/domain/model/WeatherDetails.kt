package com.example.weatherapp.domain.model

data class WeatherDetails(
    val city: String,
    val temp: Int,
    val condition: String,
    val high: Int,
    val low: Int,
    val uvIndex: Double?,
    val humidity: Int?,
    val dewPointF: Int?,
    val windSpeed: Int?,
    val windDir: String,
    val feelsLike: Int?,
    val visibilityMi: Double?,
    val sevenDay: List<DailyForecast>
)
