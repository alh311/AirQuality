package com.starshines.airquality.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AirQualityResponse(
    val timezone: String? = "",

    @SerialName("hourly")
    val hourlyData: HourlyDto? = null,
)

@Serializable
data class HourlyDto(
    val time: List<String>? = null,

    @SerialName("us_aqi")
    val aqi: List<Int>? = null,

    @SerialName("us_aqi_pm2_5")
    val pm25: List<Int>? = null,

    @SerialName("us_aqi_pm10")
    val pm10: List<Int>? = null,

    @SerialName("us_aqi_ozone")
    val ozone: List<Int>? = null,

    @SerialName("us_aqi_nitrogen_dioxide")
    val no2: List<Int>? = null,
)
