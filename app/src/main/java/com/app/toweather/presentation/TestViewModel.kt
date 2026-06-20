package com.app.toweather.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.app.toweather.data.remote.WeatherRepositoryImpl
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TestViewModel(
    private val repo: WeatherRepositoryImpl
) : ViewModel() {
    private val _uiState = MutableStateFlow(TestUiState())
    val uiState = _uiState.asStateFlow()

    fun fetchWeather(
        lon: Double,
        lat: Double,
    ) {
        viewModelScope.launch {
            val result = repo.getCurrentWeather(lat, lon)
            _uiState.update {
                it.copy(
                    lon = result.coord.lon,
                    lat = result.coord.lat,
                    weather = result.weather[0].main,
                    temp = result.main.temp,
                    feelsLike = result.main.feelsLike,
                    tempMin = result.main.tempMin,
                    tempMax = result.main.tempMax,
                    humidity = result.main.humidity,
                    wind = result.wind.speed,
                    country = result.sys.country,
                    city = result.name
                )
            }
        }

    }
}

// 팩토리 변수
val TestViewModelFactory: ViewModelProvider.Factory =
    viewModelFactory {
        initializer {
            return@initializer TestViewModel(
                repo = WeatherRepositoryImpl()
            )
        }
    }