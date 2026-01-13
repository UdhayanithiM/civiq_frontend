package com.example.civiq.data.model

import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Event
import androidx.compose.ui.graphics.vector.ImageVector

// --- Notifications ---
data class NotificationItem(
    val title: String,
    val msg: String,
    val time: String,
    val icon: ImageVector,
    val color: Color,
    val bgColor: Color
)

// --- Saved Services ---
data class SavedServiceItem(
    val id: String,
    val title: String,
    val dept: String,
    val deadline: String
)

// --- Language ---
data class LanguageItem(
    val name: String,
    val nativeName: String
)

object UserFeaturesRepository {

    fun getNotifications() = listOf(
        NotificationItem("Application Update", "Your passport application is now under review.", "2h ago", Icons.Default.Notifications, Color(0xFF1E3A8A), Color(0xFFDBEAFE)),
        NotificationItem("Action Required", "Please upload additional proof of address.", "1d ago", Icons.Default.Warning, Color(0xFFB45309), Color(0xFFFEF3C7)),
        NotificationItem("Appointment Reminder", "DMV appointment tomorrow at 10:00 AM.", "2d ago", Icons.Default.Event, Color(0xFF14532D), Color(0xFFDCFCE7))
    )

    fun getSavedServices() = listOf(
        SavedServiceItem("1", "Small Business Grant", "Commerce Dept", "Dec 31"),
        SavedServiceItem("2", "Passport Renewal", "State Dept", "None"),
        SavedServiceItem("3", "Vehicle Registration", "DMV", "Oct 15")
    )

    fun getLanguages() = listOf(
        LanguageItem("English", "English"),
        LanguageItem("Spanish", "Español"),
        LanguageItem("French", "Français"),
        LanguageItem("Chinese", "中文"),
        LanguageItem("Hindi", "हिन्दी"),
        LanguageItem("Arabic", "العربية")
    )
}