package com.starshines.airquality.ui.screen.hourly

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.ui.screen.hourly.composable.LocationAqRow
import com.starshines.airquality.ui.theme.AirQualityTheme
import kotlinx.serialization.Serializable


@Serializable
object HourlyRoute

@Composable
//@Destination<RootGraph>(start = true)
fun HourlyScreen(
//    navigator: DestinationsNavigator,
) {

    Content(
        locations = listOf(
            HourlyDataMocks.getHourlyDataFor(
                city = "San Francisco",
                state = "CA",
                zipcode = "94102",
            ),
            HourlyDataMocks.getHourlyDataFor(
                city = "Denver",
                state = "CO",
                zipcode = "80237",
            )
        ),
        onLocationClick = { },
        onAddClick = { },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(
    locations: List<HourlyData>,
    onLocationClick: (HourlyData) -> Unit,
    onAddClick: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Locations"
                    )
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.padding((innerPadding))
        ) {
            item {
                HorizontalDivider(modifier = Modifier.padding(bottom = 0.dp))
            }

            items(count = locations.size) { index ->
                val location = locations[index]
                LocationAqRow(
                    hourlyData = location,
                    modifier = Modifier
                        .clickable {
                            onLocationClick(location)
                        }
                        .padding(16.dp),
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 0.dp))
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ContentPreview() {
    AirQualityTheme {
        Content(
            locations = listOf(
                HourlyDataMocks.getHourlyDataFor(
                    city = "San Francisco",
                    state = "CA",
                    zipcode = "94102",
                ),
                HourlyDataMocks.getHourlyDataFor(
                    city = "Denver",
                    state = "CO",
                    zipcode = "80237",
                )
            ),
            onLocationClick = { },
            onAddClick = { },
        )
    }
}
