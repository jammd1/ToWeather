package com.app.toweather.presentation

data class TestUiState(
    val lon: Double = 0.0, // 경도
    val lat: Double = 0.0, // 위도
    val weather: String = "-", // 날씨
    val temp: Double = 0.0, // 기온
    val feelsLike: Double = 0.0, // 체감 온도
    val tempMin: Double = 0.0, // 최저 기온
    val tempMax: Double = 0.0, // 최대 기온
    val humidity: Int = 0, // 습도
    val wind: Double = 0.0, // 풍속
    val country: String = "없음", // 나라
    val city: String = "없음" // 도시
)