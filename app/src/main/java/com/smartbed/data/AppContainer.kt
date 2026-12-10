package com.smartbed.data

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.smartbed.network.SmartBedApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

private const val BASE_URL = "http://localhost:8000/"
private const val USE_MOCK = false

class AppContainer {

    // Configure JSON parser to ignore unexpected backend fields
    private val json = Json {
        ignoreUnknownKeys = true
    }

    // Retrofit client pointing to the Android emulator host
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    // Retrofit service implementation for these smart-bed endpoints
    val apiService: SmartBedApiService by lazy {
        retrofit.create(SmartBedApiService::class.java)
    }

    // Switch between mock data and live network calls
    val repository: SmartBedRepository by lazy {
        if (USE_MOCK) {
            MockSmartBedRepository()
        } else {
            NetworkSmartBedRepository(apiService)
        }
    }
}