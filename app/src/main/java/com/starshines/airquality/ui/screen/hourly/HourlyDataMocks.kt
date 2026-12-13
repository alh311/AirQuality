package com.starshines.airquality.ui.screen.hourly

import com.starshines.airquality.domain.model.AirQualityInstant
import com.starshines.airquality.domain.model.AirQualityValue
import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.domain.model.Location
import java.time.LocalDateTime
import kotlin.random.Random

object HourlyDataMocks {
    private val mockInstant = AirQualityInstant(
        dateTime = LocalDateTime.MIN,
        totalAqi = 10,
        pm10 = AirQualityValue(aqi = 0),
        pm25 = AirQualityValue(aqi = 0),
        no2 = AirQualityValue(aqi = 0),
        ozone = AirQualityValue(aqi = 0),
    )

    fun getHourlyDataFor(location: Location): HourlyData {

        val mockInstants = mutableListOf<AirQualityInstant>()

        repeat(24) {
            mockInstants.add(
                mockInstant.copy(
                    totalAqi = Random.nextInt(350)
                )
            )
        }

        return HourlyData(
            location = location,
            data = mockInstants,
        )
    }
}
