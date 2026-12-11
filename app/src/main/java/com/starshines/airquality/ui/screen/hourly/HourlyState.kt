package com.starshines.airquality.ui.screen.hourly

import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.domain.model.Location

data class HourlyState(
    val isLoading: Boolean = false,
    val loadingRowCount: Int = 0,
    val locations: List<Location> = emptyList(),
    val hourlyData: List<HourlyData> = emptyList(),
)
