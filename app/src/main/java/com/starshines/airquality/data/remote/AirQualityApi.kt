package com.starshines.airquality.data.remote

import com.starshines.airquality.data.remote.dto.AirQualityResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import javax.inject.Singleton

@Singleton
class AirQualityApi(
    private val httpClient: HttpClient,
) {
    suspend fun getHourlyData(
        latitude: Double,
        longitude: Double,
        timezone: String,
        startDate: String,
        endDate: String,
    ): AirQualityResponse {
        return httpClient
            .get("v1/air-quality") {
                parameter("latitude", latitude)
                parameter("longitude", longitude)
                parameter(
                    "hourly",
                    "us_aqi,us_aqi_pm2_5,us_aqi_pm10,us_aqi_ozone,us_aqi_nitrogen_dioxide"
                )
                parameter("timezone", timezone)
                parameter("start_date", startDate)
                parameter("end_date", endDate)
            }
            .body<AirQualityResponse>()
    }
}


/*
https://air-quality-api.open-meteo.com/v1/air-quality
    ?latitude=40.538167
    &longitude=-105.077
    &hourly=pm10,pm2_5,ozone,us_aqi,us_aqi_pm2_5,us_aqi_ozone,us_aqi_nitrogen_dioxide,us_aqi_pm10,nitrogen_dioxide
    &timezone=America%2FDenver
    &start_date=2026-12-13
    &end_date=2026-12-13
 */
