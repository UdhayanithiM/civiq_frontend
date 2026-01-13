package com.example.civiq.data.remote

import com.example.civiq.data.model.LoginRequest
import com.example.civiq.data.model.SignupRequest
import com.example.civiq.data.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @POST("/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<User>

    @POST("/auth/signup")
    suspend fun signup(@Body request: SignupRequest): Response<User>

    @GET("/user/profile/{userId}")
    suspend fun getProfile(@Path("userId") userId: String): Response<User>
}