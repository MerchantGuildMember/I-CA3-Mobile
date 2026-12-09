package com.smartbed.data

import android.util.Log
import com.smartbed.model.BedOut
import com.smartbed.model.ReadingOut
import com.smartbed.network.SmartBedApiService

class NetworkSmartBedRepository(
    private val apiService: SmartBedApiService
) : SmartBedRepository {

    private var accessToken: String? = null
    override suspend fun login(email: String, password: String): String {
        TODO("Not yet implemented")
    }

    override suspend fun getBeds(): List<BedOut> {
        TODO("Not yet implemented")
    }

    override suspend fun getLatestReading(bedId: String): ReadingOut? {
        TODO("Not yet implemented")
    }
}