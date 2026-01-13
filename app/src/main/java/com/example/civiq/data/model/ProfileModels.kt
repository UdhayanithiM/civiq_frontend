package com.example.civiq.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class UserProfile(
    val name: String,
    val initials: String,
    val phone: String,
    val isVerified: Boolean,
    val completionPercent: Int
)

data class ProfileStat(
    val label: String,
    val value: String,
    val icon: ImageVector,
    val colorHex: Long // e.g., 0xFF2563EB for blue
)

data class VerificationItem(
    val label: String,
    val isVerified: Boolean,
    val icon: ImageVector
)

data class Recommendation(
    val title: String,
    val desc: String,
    val isUrgent: Boolean,
    val serviceId: String
)

data class MenuItem(
    val label: String,
    val icon: ImageVector,
    val badge: String? = null,
    val route: String
)