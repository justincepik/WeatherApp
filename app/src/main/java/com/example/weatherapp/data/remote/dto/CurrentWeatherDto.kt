package com.example.weatherapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CurrentWeatherDto(
    val name: String,
    val dt: Long,
    val weather: List<WeatherDescDto>,
    val main: MainDto,
    val wind: WindDto,
    val visibility: Int? = null,
    val coord: CoordDto
)


@Serializable
data class CoordDto(
    val lon: Double,
    val lat: Double
)

@Serializable
data class WeatherDescDto(
    val main: String,
    val description: String,
    val icon: String
)

@Serializable
data class MainDto(
    val temp: Double,
    @SerialName("temp_min") val tempMin: Double,
    @SerialName("temp_max") val tempMax: Double,
    val humidity: Int
)

@Serializable
data class WindDto(
    val speed: Double,
    val deg: Int? = null
)