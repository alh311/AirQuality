package com.starshines.airquality.ui.screen.daily

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.domain.repository.AirQualityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class DailyViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val airQualityRepository: AirQualityRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(DailyState())
    val state = _state.asStateFlow()

    init {
        val route = savedStateHandle.toRoute<DailyRoute>()
        
        val location = Location(
            city = route.city,
            state = route.state,
            zipcode = route.zipcode,
            latitude = route.latitude,
            longitude = route.longitude
        )
        
        _state.update {
            it.copy(location = location)
        }
    }
}
