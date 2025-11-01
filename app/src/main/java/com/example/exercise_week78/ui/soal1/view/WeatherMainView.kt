package com.example.exercise_week78.ui.soal1.view

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.exercise_week78.data.container.AppContainer
import com.example.exercise_week78.ui.soal1.viewmodel.WeatherViewModel
import com.example.exercise_week78.ui.soal1.viewmodel.WeatherViewModelFactory

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun WeatherMainView(
    viewModel: WeatherViewModel = viewModel(
        factory = WeatherViewModelFactory(
            AppContainer().weatherRepository
        )
    )
) {
    WeatherScreen(viewModel = viewModel)
}