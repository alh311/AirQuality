package com.starshines.airquality.ui.screen.hourly

import com.starshines.airquality.domain.model.AirQualityInstant
import com.starshines.airquality.domain.model.AirQualityValue
import com.starshines.airquality.domain.model.HourlyData
import java.time.LocalDateTime
import kotlin.random.Random

object HourlyDataMocks {
    private val mockInstant = AirQualityInstant(
        dateTime = LocalDateTime.MIN,
        totalAqi = 10,
        pm10 = AirQualityValue(measurement = 0f, aqi = 0),
        pm25 = AirQualityValue(measurement = 0f, aqi = 0),
        co2 = AirQualityValue(measurement = 0f, aqi = 0),
        ozone = AirQualityValue(measurement = 0f, aqi = 0),
    )

    fun getHourlyDataFor(city: String, state: String, zipcode: String): HourlyData {

        val mockInstants= mutableListOf<AirQualityInstant>()

        for (i in 0..23) {
            mockInstants.add(
                mockInstant.copy(
                    totalAqi = Random.nextInt(350)
                )
            )
        }

        return HourlyData(
            city = city,
            state = state,
            zipcode = zipcode,
            data = mockInstants,
        )
    }
}
