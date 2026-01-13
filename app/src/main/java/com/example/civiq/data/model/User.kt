package com.example.civiq.data.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val initials: String,
    val isVerified: Boolean,
    val completionPercent: Int
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class SignupRequest(
    val name: String,
    val email: String,
    val password: String,
    val phone: String
)

object SessionManager {
    // Stores the ID of the logged-in user.
    // Defaults to "user_123" (the mock user in your Python script) for testing.
    var currentUserId: String = "user_123"
    var currentUserName: String = "John Smith"
}