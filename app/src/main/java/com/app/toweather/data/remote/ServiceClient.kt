package com.app.toweather.data.remote

import com.app.toweather.BuildConfig
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// 인터셉터
object RequestInterceptor: Interceptor {
    private const val WEATHER_KEY: String = BuildConfig.WEATHER_API_KEY

    override fun intercept(chain: Interceptor.Chain): Response {
        val originRequest = chain.request()
        val originUrl = originRequest.url

        val newUrl = originUrl.newBuilder()
            .addQueryParameter("appid", WEATHER_KEY)
            .addQueryParameter("lang", "kr")
            .addQueryParameter("units", "metric")
            .build()

        val newRequest = originRequest.newBuilder()
            .url(newUrl)
            .build()

        return chain.proceed(newRequest)
    }
}

// Retrofit 서비스 클라이언트

object ServiceClient {
    private const val BASE_URL = "https://api.openweathermap.org"

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(RequestInterceptor)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.HEADERS
        })
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val weatherService: WeatherService = retrofit.create(WeatherService::class.java)
}