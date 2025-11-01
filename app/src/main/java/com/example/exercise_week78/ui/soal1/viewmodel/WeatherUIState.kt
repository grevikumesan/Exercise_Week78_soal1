package com.example.exercise_week78.ui.soal1.viewmodel

import com.example.exercise_week78.ui.soal1.model.WeatherData

sealed class WeatherUiState {
    object Idle : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val weatherData: WeatherData) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}