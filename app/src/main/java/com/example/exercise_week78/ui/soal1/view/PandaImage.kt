package com.example.exercise_week78.ui.soal1.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.exercise_week78.R

@Composable
fun PandaImage(weatherCondition: String) {
    val pandaDrawable = when (weatherCondition) {
        "Clear" -> R.drawable.panda_matahari
        "Clouds" -> R.drawable.panda_awan
        "Rain", "Drizzle", "Thunderstorm" -> R.drawable.panda_hujan
        else -> R.drawable.panda_matahari
    }

    Image(
        painter = painterResource(id = pandaDrawable),
        contentDescription = "Panda $weatherCondition",
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),
        contentScale = ContentScale.Fit
    )
}

@Preview(showBackground = true)
@Composable
fun PandaImagePreview_Clear() {
    PandaImage(weatherCondition = "Clear")
}

@Preview(showBackground = true)
@Composable
fun PandaImagePreview_Clouds() {
    PandaImage(weatherCondition = "Clouds")
}

@Preview(showBackground = true)
@Composable
fun PandaImagePreview_Rain() {
    PandaImage(weatherCondition = "Rain")
}