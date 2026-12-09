package com.smartbed.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ReadingOut(
    val id: String,
    @SerialName("recorded_at")
    val recordedAt: String,
    val occupied: Boolean,
    @SerialName("temperature_c")
    val temperatureC: Double,
    @SerialName("humidity_percent")
    val humidityPercent: Double,
    @SerialName("light_level")
    val lightLevel: Int,
    @SerialName("heating_led_on")
    val heatingLedOn: Boolean,
    @SerialName("light_warning")
    val lightWarning: Boolean
)