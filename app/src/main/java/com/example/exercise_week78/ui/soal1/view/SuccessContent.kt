package com.example.exercise_week78.ui.soal1.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercise_week78.R
import com.example.exercise_week78.ui.soal1.model.WeatherData
import com.example.exercise_week78.ui.soal1.viewmodel.WeatherUiState
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun SuccessContent(state: WeatherUiState.Success) {
    val weather = state.weatherData

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //lokasi n nama kota
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = "Location",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = weather.cityName,
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        //tanggal
        val currentDate = SimpleDateFormat("MMMM dd", Locale.ENGLISH).format(Date())
        Text(
            text = currentDate,
            fontSize = 28.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        //waktu
        val currentTime = SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(Date())
        Text(
            text = "Updated as of $currentTime",
            fontSize = 12.sp,
            color = Color.White.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        //cuaca API
        Image(
            painter = painterResource(
                id = when (weather.weatherCondition) {
                    "Clear" -> R.drawable.matah
                    "Clouds" -> R.drawable.smile
                    "Rain", "Drizzle", "Thunderstorm" -> R.drawable.ujan
                    else -> R.drawable.panda_awan
                }
            ),
            contentDescription = weather.weatherCondition,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        //kondisi cuaca
        Text(
            text = weather.weatherCondition,
            fontSize = 24.sp,
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        //suhu
        Text(
            text = "${weather.temperature.toInt()}°C",
            fontSize = 80.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        //gambar
        PandaImage(weatherCondition = weather.weatherCondition)

        Spacer(modifier = Modifier.height(32.dp))

        //box cuaca
        WeatherDetailsGrid(weather = weather)

        Spacer(modifier = Modifier.height(24.dp))

        // terbit & terbenam
        SunriseSunsetRow()

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun WeatherDetailsGrid(weather: WeatherData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            WeatherDetailBox(
                icon = R.drawable.humidity,
                label = "HUMIDITY",
                value = "${weather.humidity}%",
                modifier = Modifier.weight(1f)
            )
            WeatherDetailBox(
                icon = R.drawable.angin,
                label = "WIND",
                value = "${weather.windSpeed.toInt()}km/h",
                modifier = Modifier.weight(1f)
            )
            WeatherDetailBox(
                icon = R.drawable.temperatur,
                label = "FEELS LIKE",
                value = "${weather.temperature.toInt()}°",
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            WeatherDetailBox(
                icon = R.drawable.vector_2,
                label = "RAIN FALL",
                value = "0.0 mm",
                modifier = Modifier.weight(1f)
            )
            WeatherDetailBox(
                icon = R.drawable.devices,
                label = "PRESSURE",
                value = "1011hPa",
                modifier = Modifier.weight(1f)
            )
            WeatherDetailBox(
                icon = R.drawable.cloud,
                label = "CLOUDS",
                value = "8%",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun WeatherDetailBox(
    icon: Int,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .aspectRatio(1f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.15f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = label,
                tint = Color.White.copy(alpha = 0.8f),
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                fontSize = 10.sp,
                color = Color.White.copy(alpha = 0.7f),
                fontWeight = FontWeight.Normal
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 14.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun SunriseSunsetRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 40.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        //terbit
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(id = R.drawable.vector),
                contentDescription = "Sunrise",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "SUNRISE",
                fontSize = 10.sp,
                color = Color.White.copy(alpha = 0.7f)
            )
            Text(
                text = "5:22 AM",
                fontSize = 14.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        //terbenam
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                painter = painterResource(id = R.drawable.vector_21png),
                contentDescription = "Sunset",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "SUNSET",
                fontSize = 10.sp,
                color = Color.White.copy(alpha = 0.7f)
            )
            Text(
                text = "5:29 PM",
                fontSize = 14.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SuccessContentPreview() {
    val fakeData = WeatherData(
        cityName = "Cepu",
        temperature = 31.0,
        weatherCondition = "Clear",
        weatherDescription = "clear sky",
        humidity = 49,
        windSpeed = 2.0
    )

    SuccessContent(WeatherUiState.Success(fakeData))
}