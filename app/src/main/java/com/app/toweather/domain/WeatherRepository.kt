package com.app.toweather.domain

import com.app.toweather.data.remote.WeatherResponse

interface WeatherRepository {
    suspend fun getCurrentWeather(
        lat: Double,
        lon: Double
    ): WeatherResponse
}