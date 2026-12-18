package com.starshines.airquality.ui.screen.hourly.composable

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.ui.composable.AqiColorBox
import com.starshines.airquality.ui.screen.hourly.HourlyDataMocks
import com.starshines.airquality.ui.theme.AirQualityTheme
import com.starshines.airquality.ui.theme.aqiGood
import com.starshines.airquality.ui.theme.aqiHazardous
import com.starshines.airquality.ui.theme.aqiModerate
import com.starshines.airquality.ui.theme.aqiUnhealthyAll
import com.starshines.airquality.ui.theme.aqiUnhealthyForSensitive
import com.starshines.airquality.ui.theme.aqiVeryUnhealthy
import java.time.LocalDateTime
import kotlin.random.Random


private val loadingColors = listOf(
    aqiGood,
    aqiModerate,
    aqiUnhealthyForSensitive,
    aqiUnhealthyAll,
    aqiVeryUnhealthy,
    aqiHazardous,
)

@Composable
fun LocationAqRow(
    location: Location,
    hourlyData: HourlyData?,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
    ) {
        Text(
            text = "${location.city}, ${location.state} (${location.zipcode})",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))


        if (hourlyData == null) {
            val loadingColor = loadingColors[Random.nextInt(until = loadingColors.size - 1)]

            LinearProgressIndicator(
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
                color = loadingColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .height(8.dp)
            )
            return
        }

        Timeline()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(32.dp)
        ) {
            // Yes, it would be more efficient to draw this on a Canvas.  May refactor later.
            hourlyData.data.forEach {
                AqiColorBox(
                    value = it.totalAqi,
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f)
                )
            }
        }
    }
}

@Composable
private fun Timeline() {
    val now = LocalDateTime.now()
    val currentHour = now.hour
    val currentHourString = (((currentHour + 11) % 12) + 1).toString()
    val threeHourString = (((currentHour + 11 + 3) % 12) + 1).toString()
    val sixHourString = (((currentHour + 11 + 6) % 12) + 1).toString()
    val nineHourString = (((currentHour + 11 + 9) % 12) + 1).toString()
    val currentMeridiem = if (currentHour < 12) "AM" else "PM"
    val nextMeridiem = if (currentHour < 12) "PM" else "AM"

    Layout(
        content = {
            val textStyle = MaterialTheme.typography.labelSmall
            Text(text = currentHourString + currentMeridiem, style = textStyle) // 0% (Start)
            Text(text = threeHourString, style = textStyle)                     // 25% (Center)
            Text(text = sixHourString, style = textStyle)                       // 50% (Center)
            Text(text = nineHourString, style = textStyle)                      // 75% (Center)
            Text(text = currentHourString + nextMeridiem, style = textStyle)    // 100% (End)
        },
        modifier = Modifier.fillMaxWidth(),
    ) { measurables, constraints ->
        val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0)) }

        layout(constraints.maxWidth, placeables.maxOf { it.height }) {
            val width = constraints.maxWidth

            // 0%
            placeables[0].placeRelative(0, 0)

            // 25%
            val x2 = (width * 0.25f - placeables[1].width / 2f).toInt()
            placeables[1].placeRelative(x2, 0)

            // 50%
            val x3 = (width * 0.50f - placeables[2].width / 2f).toInt()
            placeables[2].placeRelative(x3, 0)

            // 75%
            val x4 = (width * 0.75f - placeables[3].width / 2f).toInt()
            placeables[3].placeRelative(x4, 0)

            // 100%
            val x5 = width - placeables[4].width
            placeables[4].placeRelative(x5, 0)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LocationAqRowPreview() {
    val location = Location(
        city = "City",
        state = "State",
        zipcode = "00000",
        latitude = 0.0,
        longitude = 0.0,
    )

    AirQualityTheme {
        LocationAqRow(
            location = location,
            hourlyData = HourlyDataMocks.getHourlyDataFor(location = location),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun LocationAqRowLoadingPreview() {
    val location = Location(
        city = "City",
        state = "State",
        zipcode = "00000",
        latitude = 0.0,
        longitude = 0.0,
    )

    AirQualityTheme {
        Surface {
            LocationAqRow(
                location = location,
                hourlyData = null,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
