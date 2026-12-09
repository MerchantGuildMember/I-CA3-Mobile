package com.smartbed.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BedOut(
    val id: String,
    @SerialName("resident_name")
    val residentName: String,
    val timezone: String
)
