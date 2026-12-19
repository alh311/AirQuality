package com.starshines.airquality.ui.screen.hourly

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.domain.repository.AirQualityRepository
import com.starshines.airquality.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HourlyViewModel @Inject constructor(
    private val airQualityRepository: AirQualityRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(HourlyState())
    val state = _state.asStateFlow()

    fun fetchData() {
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

            locations.forEach { location ->
                launch {
                    when (val response =
                        airQualityRepository.getTwelveHourAqi(location = location)) {
                        is Resource.Success -> {
                            _state.update { currentState ->
                                val updatedList =
                                    currentState.hourlyData.filterNot { it.location == location } + response.data
                                currentState.copy(hourlyData = updatedList)
                            }
                        }

                        // TODO: handle error state
                        else -> Unit
                    }
                }
            }
        }
    }
}
