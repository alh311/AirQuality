package com.starshines.airquality.ui.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.starshines.airquality.ui.theme.AirQualityTheme
import com.starshines.airquality.ui.theme.aqiGood
import com.starshines.airquality.ui.theme.aqiHazardous
import com.starshines.airquality.ui.theme.aqiModerate
import com.starshines.airquality.ui.theme.aqiUnhealthyAll
import com.starshines.airquality.ui.theme.aqiUnhealthyForSensitive
import com.starshines.airquality.ui.theme.aqiVeryUnhealthy

@Composable
fun AqiColorBox(
    value: Int,
    modifier: Modifier = Modifier
) {
    val color = when (value) {
        in 0..50 -> aqiGood
        in 51..100 -> aqiModerate
        in 101..150 -> aqiUnhealthyForSensitive
        in 151..200 -> aqiUnhealthyAll
        in 201..300 -> aqiVeryUnhealthy
        else -> aqiHazardous
    }

    Box(modifier = modifier.background(color = color))
}

@Preview
@Composable
private fun AqiColorBoxPreview() {
    AirQualityTheme {
        val values = listOf(5, 75, 125, 175, 250, 500)

        Column {
            for (i in 0..<6) {
                AqiColorBox(
                    value = values[i],
                    modifier = Modifier.size(50.dp),
                )
            }
        }
    }
}
