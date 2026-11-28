package com.example.weekplanner.data

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET

@Serializable
data class Tip(val id: Int, val title: String, val text: String)

interface TipsApi {
    @GET("tips.json")
    suspend fun getTips(): List<Tip>
}

class TipsRepository {
    private val api = Retrofit.Builder()
        .baseUrl("https://raw.githubusercontent.com/Meir006/WeekPlanner/main/app/src/")
        .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(TipsApi::class.java)

    suspend fun getTips(): List<Tip> = api.getTips()
}