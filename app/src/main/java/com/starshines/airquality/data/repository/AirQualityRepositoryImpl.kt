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

        val now = LocalDateTime.now().truncatedTo(ChronoUnit.HOURS)
        val twelveHoursFromNow = now.plusHours(12)
        val cachedData = cache[location.cacheKey]

        return try {
            if (forceRefresh || cachedData == null || cachedData.hasDateRange(
                    now,
                    twelveHoursFromNow
                )
            ) {

                val timezone = ZoneId.systemDefault().id

                val response = api.getHourlyData(
                    latitude = location.latitude,
                    longitude = location.longitude,
                    timezone = timezone,
                    startDate = now.format(DateTimeFormatter.ISO_LOCAL_DATE),
                    endDate = twelveHoursFromNow.format(DateTimeFormatter.ISO_LOCAL_DATE),
                )

                val hourlyData = response.hourlyData?.toHourlyData(location)
                val cacheValue = CacheValue(
                    value = hourlyData,
                )

                mutex.withLock {
                    cache[location.cacheKey] = cacheValue
                }
            }

            val data = cache[location.cacheKey]?.value
            if (data != null) {
                val filteredData = data.copy(
                    data = data.data.filter { it.dateTime in now..<twelveHoursFromNow }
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
    fun hasDateRange(startDate: LocalDateTime, endDate: LocalDateTime) =
        value != null
                && startDate >= value.data.first().dateTime
                && endDate <= value.data.last().dateTime
}
