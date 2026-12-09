package com.smartbed.data

import com.smartbed.model.BedOut
import com.smartbed.model.ReadingOut

// Interface

interface SmartBedRepository {

    // Authenticate with email and password then returnm access token
    suspend fun login(email: String, password: String): String

    // Fetch accessible beds to the loggedin user
    suspend fun getBeds(): List<BedOut>

    // Fetch latest reading for specific bed and null if none exist
    suspend fun getLatestReading(bedId: String): ReadingOut?
}