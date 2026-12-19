package com.starshines.airquality.domain.repository

import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.domain.util.Resource

interface AirQualityRepository {

    suspend fun getTwelveHourAqi(
        location: Location,
        forceRefresh: Boolean = false,
    ): Resource<HourlyData>

    suspend fun getSevenDayAqi(
        location: Location,
        forceRefresh: Boolean = false,
    ): Resource<HourlyData>
}
