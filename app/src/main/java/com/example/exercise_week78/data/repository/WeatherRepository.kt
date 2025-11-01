package com.example.exercise_week78.data.repository

import com.example.exercise_week78.data.service.WeatherService
import com.example.exercise_week78.ui.soal1.model.WeatherData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(
    private val weatherService: WeatherService,
    private val apiKey: String
) {
    suspend fun getWeather(cityName: String): Result<WeatherData> {
        return withContext(Dispatchers.IO) {
            try {
                val response = weatherService.getWeather(
                    cityName = cityName,
                    apiKey = apiKey,
                    units = "metric"
                )

                val weatherData = WeatherData(
                    cityName = response.name,
                    temperature = response.main.temp,
                    weatherCondition = response.weather.firstOrNull()?.main ?: "Unknown",
                    weatherDescription = response.weather.firstOrNull()?.description ?: "",
                    humidity = response.main.humidity,
                    windSpeed = response.wind.speed
                )

                Result.success(weatherData)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}