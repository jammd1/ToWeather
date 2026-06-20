package com.app.toweather.data.remote

import com.google.gson.annotations.SerializedName

// 일기예보 DTO
data class ForecastResponses(
    val list: List<Forecast>,
    val city: Map<String, Any?>,
)

data class Forecast(
    val main: Map<String, Any?>,
    val weather: Map<String, Any?>,
    val clouds: Map<String, Any?>,
    val wind: Map<String, Any?>,
    val visibility: Double,
    val rain: Map<String, Any?>,
    @SerializedName("dt_txt")
    val dateTime: String
)