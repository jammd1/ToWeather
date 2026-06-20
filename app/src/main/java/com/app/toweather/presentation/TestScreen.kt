package com.app.toweather.presentation

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TestScreen(
    modifier: Modifier,
    viewModel: TestViewModel = viewModel(factory = TestViewModelFactory)
) {
    val scrollState: ScrollState = rememberScrollState()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    Column(
        modifier = modifier.scrollable(
            scrollState,
            orientation = Orientation.Vertical,
        )
    ) {
        Text(
            text = "현재 ${uiState.country}/${uiState.city} 날씨: ${uiState.weather}"
        )
        VerticalDivider(
            modifier= Modifier.height(3.dp),
            thickness = 4.dp,
            color = Color.Black
        )
        Row() {
            Text(
                text = "위/경도"
            )
            Text(
                text = "위도: ${uiState.lat}"
            )
            Text(
                text = "경도: ${uiState.lon}"
            )
        }
        VerticalDivider(
            modifier= Modifier.height(3.dp),
            thickness = 4.dp,
            color = Color.Black
        )
        Text(
            text = "현재 온도: ${uiState.temp}도"
        )
        Text(
            text = "체감 온도: ${uiState.feelsLike}도"
        )
        VerticalDivider(
            modifier= Modifier.height(3.dp),
            thickness = 4.dp,
            color = Color.Black
        )
        Text(
            text = "최저 기온: ${uiState.tempMin}"
        )
        Text(
            text = "최대 기온: ${uiState.tempMax}"
        )
        VerticalDivider(
            modifier= Modifier.height(3.dp),
            thickness = 4.dp,
            color = Color.Black
        )
        Text(
            text = "습도: ${uiState.humidity}"
        )
        Text(
            text = "풍속: ${uiState.wind}/ms"
        )

        Button(
            onClick = {
                viewModel.fetchWeather(lat = 37.553881, lon =  126.970488)
            }
        ) {
            Text(
                text = "서울역 날씨 보기"
            )
        }

    }
}