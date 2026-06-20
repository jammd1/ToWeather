package com.app.toweather.data.remote

import androidx.compose.runtime.retain.R
import com.google.gson.annotations.SerializedName

// 날씨 DTO
data class WeatherResponse(
    val coord: Coord, // lat, lon
    val weather: List<Weather>, // weather description
    val main: Main, // temps
    val visibility: Double,
    val wind: Wind, // winds
    val rain: Rain?, // rains
    val clouds: Clouds,
    val sys: Sys,
    val timezone: Long,
    val name: String,
)

data class Coord(
    val lon: Double,
    val lat: Double,
)

data class Weather(
    val main: String,
    val description: String,
)

data class Main(
    val temp: Double,
    @SerializedName("feels_like")
    val feelsLike: Double,
    @SerializedName("temp_min")
    val tempMin: Double,
    @SerializedName("temp_max")
    val tempMax: Double,
    val pressure: Int,
    val humidity: Int,
)

data class Wind(
    val speed: Double,
)

data class Rain(
    @SerializedName("1h")
    val perHour: Double
)

data class Clouds(
    val all: Int
)

data class Sys(
    val country: String,
    val sunrise: Long,
    val sunset: Long
)
