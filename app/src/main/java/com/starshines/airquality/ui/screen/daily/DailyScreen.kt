package com.starshines.airquality.ui.screen.daily

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.ui.theme.AirQualityTheme
import kotlinx.serialization.Serializable

@Serializable
data class DailyRoute(
    val city: String,
    val state: String,
    val zipcode: String,
    val latitude: Double,
    val longitude: Double,
)

@Composable
fun DailyScreen(
    viewModel: DailyViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit,
) {

    val state by viewModel.state.collectAsState()

    Content(
        state = state,
        onNavigateBack = onNavigateBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Content(
    state: DailyState,
    onNavigateBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "7-Day Forecast")
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
        ) {
            val location = state.location
            Text(
                text = "${location?.city}, ${location?.state} (${location?.zipcode})",
                style = MaterialTheme.typography.titleLarge
            )

            LazyRow() {
                item {
                    Text(text = "TODO")
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun ContentPreview() {
    AirQualityTheme {
        Content(
            state = DailyState(
                location = Location(
                    city = "San Francisco",
                    state = "CA",
                    zipcode = "94102",
                    latitude = 37.7749,
                    longitude = -122.4194,
                ),
            ),
            onNavigateBack = { }
        )
    }
}
