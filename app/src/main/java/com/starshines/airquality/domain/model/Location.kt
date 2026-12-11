package com.starshines.airquality.domain.model

data class Location(
    val city: String,
    val state: String,
    val zipcode: String,
    val latitude: Double,
    val longitude: Double,
)
