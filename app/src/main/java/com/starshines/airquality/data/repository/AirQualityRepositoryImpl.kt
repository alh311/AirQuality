package com.starshines.airquality.data.repository

import com.starshines.airquality.data.mapper.toHourlyData
import com.starshines.airquality.data.remote.AirQualityApi
import com.starshines.airquality.domain.model.HourlyData
import com.starshines.airquality.domain.model.Location
import com.starshines.airquality.domain.repository.AirQualityRepository
import com.starshines.airquality.domain.util.Resource
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AirQualityRepositoryImpl @Inject constructor(
    private val api: AirQualityApi,
) : AirQualityRepository {

    private var cache: MutableMap<String, CacheValue> = mutableMapOf()
    private val mutex = Mutex()

    override suspend fun getTwelveHourAqi(
        location: Location,
        forceRefresh: Boolean
    ): Resource<HourlyData> {

        // start time using current hour
        val startTime = LocalDateTime.now().truncatedTo(ChronoUnit.HOURS)
        // Twelve hours from now minus a minute
        val endTime = startTime.plusHours(12).minusMinutes(1)

        return getAqi(
            location = location,
            startTime = startTime,
            endTime = endTime,
            forceRefresh = forceRefresh
        )
    }

    override suspend fun getSevenDayAqi(
        location: Location,
        forceRefresh: Boolean
    ): Resource<HourlyData> {

        // The beginning of the current day
        val startTime = LocalDateTime.now().truncatedTo(ChronoUnit.DAYS)
        // Seven days from today (subtracting a minute to not go into the eighth day)
        val endTime = startTime.plusDays(7).minusMinutes(1)

        return getAqi(
            location = location,
            startTime = startTime,
            endTime = endTime,
            forceRefresh = forceRefresh
        )
    }

    private suspend fun getAqi(
        location: Location,
        startTime: LocalDateTime,
        endTime: LocalDateTime,
        forceRefresh: Boolean,
    ): Resource<HourlyData> {
        val cachedData = cache[location.cacheKey]

        return try {
            if (forceRefresh || cachedData == null || cachedData.hasTimeRange(
                    startTime = startTime,
                    endTime = endTime
                )
            ) {

                val timezone = ZoneId.systemDefault().id

                val response = api.getHourlyData(
                    latitude = location.latitude,
                    longitude = location.longitude,
                    timezone = timezone,
                    startDate = startTime.format(DateTimeFormatter.ISO_LOCAL_DATE),
                    endDate = endTime.format(DateTimeFormatter.ISO_LOCAL_DATE),
                )

                val hourlyData = response.hourlyData?.toHourlyData(location)
                val cacheValue = CacheValue(value = hourlyData)

                mutex.withLock {
                    cache[location.cacheKey] = cacheValue
                }
            }

            val data = cache[location.cacheKey]?.value
            if (data != null) {
                val filteredData = data.copy(
                    data = data.data.filter { it.dateTime in startTime..endTime }
                )
                Resource.Success(data = filteredData)
            } else {
                Resource.Error(message = "Cached data was null.")
            }
        } catch (e: Exception) {
            Resource.Error(
                message = e.localizedMessage ?: "Unknown API error.",
                exception = e,
            )
        }
    }
}

private val Location.cacheKey: String
    get() = "${this.latitude}x${this.longitude}"

private data class CacheValue(
    val value: HourlyData?,
) {
    fun hasTimeRange(startTime: LocalDateTime, endTime: LocalDateTime) =
        value != null
                && startTime >= value.data.first().dateTime
                && endTime <= value.data.last().dateTime
}
