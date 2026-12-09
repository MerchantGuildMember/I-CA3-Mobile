package com.smartbed.data

import com.smartbed.model.BedOut
import com.smartbed.model.ReadingOut
import kotlinx.coroutines.delay

class MockSmartBedRepository : SmartBedRepository {

    // Simulate login & return fake access token
    override suspend fun login(email: String, password: String): String {
        delay(500)
        return "mock-access-token"
    }

    // returns 3 hard-coded beds after a delay
    override suspend fun getBeds(): List<BedOut> {
        delay(500)
        return listOf(
            BedOut(
                id = "bed-1",
                residentName = "Maureen",
                timezone = "Europe/Dublin"
            ),
            BedOut(
                id = "bed-2",
                residentName = "Arthur",
                timezone = "Europe/Dublin"
            ),
            BedOut(
                id = "bed-3",
                residentName = "Nora",
                timezone = "Europe/London"
            )
        )
    }

    // Returns fake latest reading for the requested bed
    override suspend fun getLatestReading(bedId: String): ReadingOut {
        delay(500)
        return ReadingOut(
            id = "reading-1",
            recordedAt = "2026-12-09T23:00:00Z",
            occupied = true,
            temperatureC = 20.5,
            humidityPercent = 48.0,
            lightLevel = 12,
            heatingLedOn = false,
            lightWarning = false
        )
    }
}