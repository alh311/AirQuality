package com.starshines.airquality.ui.screen.hourly

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.starshines.airquality.domain.model.Location
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class HourlyViewModel @Inject constructor(

) : ViewModel() {

    private val _state = MutableStateFlow(HourlyState())
    val state = _state.asStateFlow()

    init {
        // TODO: Pull saved locations from database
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

        // Update state with locations
        _state.update {
            it.copy(locations = locations)
        }

        viewModelScope.launch {
            // TODO: make network calls for each location to get hourly data
            // Simulate network call
            delay(2000.milliseconds)

            // First network call returns data
            _state.update {
                it.copy(
                    hourlyData = listOf(
                        HourlyDataMocks.getHourlyDataFor(location = locations[1]),
                    )
                )
            }

            // Second call is taking longer
            delay(2000.milliseconds)

            // Second simulated call finishes
            _state.update {
                it.copy(
                    hourlyData = it.hourlyData + HourlyDataMocks.getHourlyDataFor(location = locations[0])
                )
            }
        }
    }
}
