package com.example.exercise_week78.data.container

import com.example.exercise_week78.data.repository.WeatherRepository
import com.example.exercise_week78.data.service.WeatherService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class AppContainer {
    companion object {
        private const val BASE_URL = "https://api.openweathermap.org/"
        private const val API_KEY = "a6775bad40cc6b47a1ec8294c4a8b5f8"
    }

    // Tanpa logging interceptor (biar ga error)
    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val weatherService: WeatherService = retrofit.create(WeatherService::class.java)

    val weatherRepository: WeatherRepository = WeatherRepository(weatherService, API_KEY)
}