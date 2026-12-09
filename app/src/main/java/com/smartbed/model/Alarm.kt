package com.smartbed.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AlarmOut(
    val id: String,
    val time: String,
    val label: String,
    val enabled: Boolean,
    @SerialName("snooze_minutes")
    val snoozeMinutes: Int,
    @SerialName("snoozed_until")
    val snoozedUntil: String? = null
)