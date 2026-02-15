package com.example.weatherapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OneCallDto(
    val current: OneCallCurrentDto,
    val daily: List<OneCallDailyDto> = emptyList()
)

@Serializable
data class OneCallCurrentDto(
    val uvi: Double? = null,
    @SerialName("feels_like") val feelsLike: Double? = null,
    val dew_point: Double? = null,
    val humidity: Int? = null,
    val visibility: Int? = null
)

@Serializable
data class OneCallDailyDto(
    val dt: Long,
    val temp: OneCallTempDto,
    val weather: List<WeatherDescDto>
)

@Serializable
data class OneCallTempDto(
    val min: Double,
    val max: Double
)
