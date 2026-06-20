package com.app.toweather.data.remote

import android.util.Log
import com.app.toweather.domain.WeatherRepository

// Weather 레포 구현체
class WeatherRepositoryImpl: WeatherRepository {
    override suspend fun getCurrentWeather(
        lat: Double,
        lon: Double
    ): WeatherResponse {
        val client = ServiceClient.weatherService
        val response = client.getCurrentWeather(
            lat = lat,
            lon = lon
        )

        Log.d("Log", response.toString())
        if (response.isSuccessful) {
            return response.body()!!
        }
        throw Exception("api connection failed")
    }
}