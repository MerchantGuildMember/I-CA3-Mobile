package com.smartbed.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SettingsOut(
    @SerialName("target_temperature_c")
    val targetTemperatureC: Double,
    @SerialName("light_warning_threshold")
    val lightWarningThreshold: Int,
    @SerialName("heating_enabled")
    val heatingEnabled: Boolean
)