package com.example.weatherapp.domain.model

data class WeatherDashboard(
    val city: String,
    val temp: Int,
    val condition: String,
    val high: Int,
    val low: Int,
    val heroImageUrl: String,
    val hourly: List<HourlyForecast>,
    val humidity: Int,
    val windSpeed: Int
)


