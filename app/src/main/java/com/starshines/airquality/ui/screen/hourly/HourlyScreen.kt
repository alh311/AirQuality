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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.ui.screen.hourly.composable.LocationAqRow
import com.starshines.airquality.ui.theme.AirQualityTheme
import kotlinx.serialization.Serializable


@Serializable
object HourlyRoute

@Composable
//@Destination<RootGraph>(start = true)
fun HourlyScreen(
    viewModel: HourlyViewModel = hiltViewModel(),
    onLocationClick: (Location) -> Unit,
//    navigator: DestinationsNavigator,
) {

    val state by viewModel.state.collectAsState()

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.fetchData()
    }

    Content(
        state = state,
        onLocationClick = onLocationClick,
        onAddClick = { },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(
    state: HourlyState,
    onLocationClick: (Location) -> Unit,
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

            items(count = state.locations.size) { index ->
                val location = state.locations[index]
                val hourlyData = state.hourlyData.firstOrNull { it.location == location }

                LocationAqRow(
                    location = location,
                    hourlyData = hourlyData,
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
    val locations = listOf(
        Location(
            city = "San Francisco",
            state = "CA",
            zipcode = "94102",
            latitude = 37.7749,
            longitude = -122.4194,
        ),
        Location(
            city = "Denver",
            state = "CO",
            zipcode = "80237",
            latitude = 39.7392,
            longitude = -104.9903,
        )
    )

    val state = HourlyState(
        locations = locations,
        hourlyData = listOf(
            HourlyDataMocks.getHourlyDataFor(locations[0]),
            HourlyDataMocks.getHourlyDataFor(locations[1])
        ),
    )
    AirQualityTheme {
        Content(
            state = state,
            onLocationClick = { },
            onAddClick = { },
        )
    }
}
