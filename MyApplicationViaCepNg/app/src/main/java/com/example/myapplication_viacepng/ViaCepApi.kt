package com.example.myapplication_viacepng

import retrofit2.Response
import retrofit2.http.GET

interface ViaCepApi {
    @GET("/ws/30130-000/json")
    suspend fun get() : Response
}