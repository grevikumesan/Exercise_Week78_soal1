package com.example.exercise_week78.ui.soal1.route

sealed class Screen(val route: String) {
    object Weather : Screen("weather")
}