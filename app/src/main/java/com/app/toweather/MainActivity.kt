package com.app.toweather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.app.toweather.presentation.TestScreen
import com.app.toweather.ui.theme.ToWeatherTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        /*// 테스트용 코드 서울역 기준
        lifecycleScope.launch {
            val result = WeatherRepositoryImpl().getCurrentWeather(37.553881, 126.970488)
            Log.d("TAG", result.toString())
        }*/
        setContent {
            ToWeatherTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TestScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}