package com.example.exercise_week78.ui.soal1.model

data class WeatherData(
    val cityName: String,
    val temperature: Double,
    val weatherCondition: String,
    val weatherDescription: String,
    val humidity: Int,
    val windSpeed: Double
)