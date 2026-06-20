package com.app.toweather.data.remote


import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
// 서비스 요청 인터페이스
interface WeatherService {
    // 날씨
    @GET("data/2.5/weather")
    suspend fun getCurrentWeather(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
    ): Response<WeatherResponse>

    // 예보
    @GET("data/2.5/forecast")
    suspend fun getForecast(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
    ): Response<ForecastResponses>
}