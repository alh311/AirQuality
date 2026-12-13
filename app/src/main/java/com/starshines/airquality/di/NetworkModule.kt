package com.starshines.airquality.di

import com.starshines.airquality.data.remote.AirQualityApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.ANDROID
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    private const val BASE_AIR_QUALITY_URL = "https://air-quality-api.open-meteo.com/"

    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient {
        return HttpClient(OkHttp.create()) {
            defaultRequest {
                url(BASE_AIR_QUALITY_URL)
                header(HttpHeaders.ContentType, ContentType.Application.Json)
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        // Ignores keys in the JSON that don't exist in the DTO
                        ignoreUnknownKeys = true
                        // Uses DTO-defined default value if JSON value doesn't match the type
                        coerceInputValues = true
                    }
                )
            }

            install(Logging) {
                logger = Logger.ANDROID
                // Logs everything about HTTP request and response
                level = LogLevel.BODY
            }
        }
    }

    @Provides
    @Singleton
    fun provideAirQualityApi(httpClient: HttpClient): AirQualityApi {
        return AirQualityApi(httpClient = httpClient)
    }
}
