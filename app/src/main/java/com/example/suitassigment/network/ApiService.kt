package com.example.suitassigment.network

import com.example.suitassigment.model.UserResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiService {

    @GET("api/users")
    suspend fun getUsers(
        @Header("x-api-key") apiKey: String,
        @Query("page") page: Int,
        @Query("per_page") perPage: Int
    ): UserResponse

}