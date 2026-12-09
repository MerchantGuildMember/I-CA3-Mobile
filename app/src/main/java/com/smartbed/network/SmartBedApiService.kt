package com.smartbed.network

import com.smartbed.model.BedOut
import com.smartbed.model.ReadingOut
import com.smartbed.model.TokenOut
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path

// Retrofit interface

interface SmartBedApiService {

    @FormUrlEncoded
    @POST("api/auth/login")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): TokenOut

    @GET("api/beds")
    suspend fun getBeds(
        @Header("Authorization") authorization: String
    ): List<BedOut>

    @GET("api/beds/{bed_id}/readings/latest")
    suspend fun getLatestReading(
        @Header("Authorization") authorization: String,
        @Path("bed_id") bedId: String
    ): ReadingOut
}

