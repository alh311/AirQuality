package com.starshines.airquality.data.mapper

import com.starshines.airquality.data.remote.dto.HourlyDto
import com.starshines.airquality.domain.model.AirQualityInstant
import com.starshines.airquality.domain.model.AirQualityValue
import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.domain.model.Location
import java.time.LocalDateTime

fun HourlyDto.toHourlyData(location: Location): HourlyData {
    val times = this.time ?: throw NullPointerException("Time list was null.")

    return HourlyData(
        location = location,
        data = times.mapIndexed { index, dateTimeString ->
            AirQualityInstant(
                dateTime = LocalDateTime.parse(dateTimeString),
                totalAqi = aqi!![index],
                pm10 = AirQualityValue(pm10!![index]),
                pm25 = AirQualityValue(pm25!![index]),
                no2 = AirQualityValue(no2!![index]),
                ozone = AirQualityValue(ozone!![index])
            )
        }
    )
}
