package com.starshines.airquality.domain.model

import java.time.LocalDateTime

data class HourlyData(
    val city: String,
    val state: String,
    val zipcode: String,
    val data: List<AirQualityInstant>,
)

data class AirQualityInstant(
    val dateTime: LocalDateTime,
    val totalAqi: Int,
    val pm10: AirQualityValue,
    val pm25: AirQualityValue,
    val co2: AirQualityValue,
    val ozone: AirQualityValue,
)

data class AirQualityValue(
    val measurement: Float,
    val aqi: Int,
)
