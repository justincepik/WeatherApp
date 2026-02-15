package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.WeatherDashboard
import com.example.weatherapp.domain.model.WeatherDetails

interface WeatherRepository {
    suspend fun getDashboard(city: String): WeatherDashboard
    suspend fun getDetails(city: String): WeatherDetails
}