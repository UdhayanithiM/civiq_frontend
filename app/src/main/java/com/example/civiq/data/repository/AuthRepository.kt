package com.example.civiq.data.repository

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

interface AuthRepository {
    suspend fun login(email: String, pass: String): Result<Boolean>
    suspend fun signup(name: String, email: String, pass: String): Result<Boolean>
}

// Mock implementation - mimicking the React setTimeout
class AuthRepositoryImpl : AuthRepository {
    override suspend fun login(email: String, pass: String): Result<Boolean> {
        delay(1000) // Simulate network delay
        return if (email.isNotEmpty() && pass.isNotEmpty()) {
            Result.success(true)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }
    override suspend fun signup(name: String, email: String, pass: String): Result<Boolean> {
        delay(1000) // Simulate API call
        // Mock validation: success if fields are not empty
        return if (name.isNotBlank() && email.isNotBlank() && pass.length >= 8) {
            Result.success(true)
        } else {
            Result.failure(Exception("Signup failed. Please check your inputs."))
        }
    }
}