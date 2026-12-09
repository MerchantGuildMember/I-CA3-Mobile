package com.smartbed.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NightOut(
    val night: String,
    val bedtime: String,
    val wake: String,
    @SerialName("in_bed_minutes")
    val inBedMinutes: Int,
    @SerialName("bed_exits")
    val bedExits: Int,
    @SerialName("avg_temperature_c")
    val avgTemperatureC: Double,
    @SerialName("avg_humidity_percent")
    val avgHumidityPercent: Double,
    @SerialName("in_progress")
    val inProgress: Boolean
)