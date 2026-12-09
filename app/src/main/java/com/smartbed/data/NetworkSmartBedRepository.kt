package com.smartbed.data

import android.content.ContentValues.TAG
import android.util.Log
import com.smartbed.model.BedOut
import com.smartbed.model.ReadingOut
import com.smartbed.network.SmartBedApiService

class NetworkSmartBedRepository(
    private val apiService: SmartBedApiService
) : SmartBedRepository {

    // We keep tokeni n memory on repo instance once login succeeds and reuse automatically in getBeds() and getLatestReading()
    private var accessToken: String? = null

    // Authenticates with email and password, saves the token, and returns it
    override suspend fun login(email: String, password: String): String {
        Log.d(TAG, "login(email=$email)")
        return try {
            val token = apiService.login(username = email, password = password)
            accessToken = token.accessToken
            token.accessToken
        } catch (e: Exception) {
            Log.e(TAG, "login failed for $email", e)
            throw e
        }
    }

    // Fetches beds accessible to the logged-in user
    override suspend fun getBeds(): List<BedOut> {
        Log.d(TAG, "getBeds()")
        return try {
            apiService.getBeds(bearerHeader())
        } catch (e: Exception) {
            Log.e(TAG, "getBeds failed", e)
            throw e
        }
    }

    // Fetches the latest reading for a specific bed, or null if none exists
    override suspend fun getLatestReading(bedId: String): ReadingOut? {
        Log.d(TAG, "getLatestReading(bedId=$bedId)")
        return try {
            apiService.getLatestReading(bearerHeader(), bedId)
        } catch (e: Exception) {
            Log.e(TAG, "getLatestReading failed for bedId=$bedId", e)
            throw e
        }
    }

    // Builds the Authorization header from the saved token
    private fun bearerHeader(): String {
        val token = accessToken ?: throw IllegalStateException("Not logged in: missing access token")
        return "Bearer $token"
    }

    companion object {
        private const val TAG = "SmartBedRepo"
    }
}