package com.example.weatherapp.domain.repository.impl

import com.example.weatherapp.data.remote.OpenWeatherApi
import com.example.weatherapp.domain.model.DailyForecast
import com.example.weatherapp.domain.model.HourlyForecast
import com.example.weatherapp.domain.model.WeatherDashboard
import com.example.weatherapp.domain.model.WeatherDetails
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.util.capitalizeFirst
import com.example.weatherapp.util.degreesToCardinal
import com.example.weatherapp.util.epochToDayShort
import com.example.weatherapp.util.epochToHourLabel
import javax.inject.Inject
import kotlin.math.roundToInt

class WeatherRepositoryImpl @Inject constructor(private val api: OpenWeatherApi) :
    WeatherRepository {
    override suspend fun getDashboard(city: String): WeatherDashboard {
        val current = api.currentByCity(city)
        val forecast = api.forecastByCity(city)

        val temp = current.main.temp.roundToInt()
        val high = current.main.tempMax.roundToInt()
        val low = current.main.tempMin.roundToInt()
        val condition = current.weather.firstOrNull()?.main ?: "-"
        val icon = current.weather.firstOrNull()?.icon ?: "01d"

        val heroImageUrl =
            "https://images.unsplash.com/photo-1527482797697-8795b05a13fe?auto=format&fit=crop&w=1200&q=60"

        val hourly = forecast.list.take(6).mapIndexed { idx, it ->
            HourlyForecast(
                label = if (idx == 0) "NOW" else epochToHourLabel(it.dt),
                icon = it.weather.firstOrNull()?.icon ?: icon,
                temp = it.main.temp.roundToInt(),
                isNow = idx == 0
            )
        }

        return WeatherDashboard(
            city = current.name,
            temp = temp,
            condition = condition.capitalizeFirst(),
            high = high,
            low = low,
            heroImageUrl = heroImageUrl,
            hourly = hourly,
            humidity = current.main.humidity,
            windSpeed = current.wind.speed.roundToInt()
        )
    }

    override suspend fun getDetails(city: String): WeatherDetails {
        val current = api.currentByCity(city)
        val coord = current.coord

        // OneCall optional – wenn es fehlschlägt, füllen wir mit Fallbacks.
        val oneCall = runCatching { api.oneCall(coord.lat, coord.lon) }.getOrNull()

        val sevenDay = oneCall?.daily?.take(5)?.mapIndexed { idx, d ->
            DailyForecast(
                dayLabel = if (idx == 0) "Today" else epochToDayShort(d.dt),
                icon = d.weather.firstOrNull()?.icon ?: "01d",
                min = d.temp.min.roundToInt(),
                max = d.temp.max.roundToInt()
            )
        } ?: emptyList()

        val windDir = degreesToCardinal(current.wind.deg ?: 0)

        return WeatherDetails(
            city = current.name,
            temp = current.main.temp.roundToInt(),
            condition = (current.weather.firstOrNull()?.main ?: "-").capitalizeFirst(),
            high = current.main.tempMax.roundToInt(),
            low = current.main.tempMin.roundToInt(),
            uvIndex = oneCall?.current?.uvi,
            humidity = oneCall?.current?.feelsLike?.roundToInt(),
            dewPointF = oneCall?.current?.dew_point?.roundToInt(),
            windSpeed = current.wind.speed.roundToInt(),
            windDir = windDir,
            feelsLike = oneCall?.current?.feelsLike?.roundToInt(),
            visibilityMi = ((oneCall?.current?.visibility ?: current.visibility
            ?: 0) / 1069.34).takeIf { it > 0 },
            sevenDay = sevenDay
        )
    }

}