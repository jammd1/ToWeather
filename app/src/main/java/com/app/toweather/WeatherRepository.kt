package com.app.toweather

import com.app.toweather.data.remote.WeatherResponse

interface WeatherRepository {
    suspend fun getCurrentWeather(
        lat: Double,
        lon: Double
    ): WeatherResponse
}