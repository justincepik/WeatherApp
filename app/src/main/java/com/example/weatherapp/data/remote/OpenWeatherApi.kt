package com.example.weatherapp.data.remote

import com.example.weatherapp.data.remote.dto.CurrentWeatherDto
import com.example.weatherapp.data.remote.dto.ForecastDto
import com.example.weatherapp.data.remote.dto.OneCallDto
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenWeatherApi {

    @GET("data/2.5/weather")
    suspend fun currentByCity(
        @Query("q") city: String
    ): CurrentWeatherDto


    //5 day / 3 hour forecast
    @GET("data/2.5/forecast")
    suspend fun forecastByCity(
        @Query("q") city: String
    ): ForecastDto

    @GET("data/3.0/onecall")
    suspend fun oneCall(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("exclude") exclude: String = "minutely,alerts"
    ): OneCallDto
}