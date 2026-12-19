package com.starshines.airquality.ui.screen.daily

import com.starshines.airquality.domain.model.Location

data class DailyState(
    val location: Location? = null,
    val isLoading: Boolean = false,
)
