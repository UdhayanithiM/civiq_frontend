package com.example.civiq.data.model

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Lock

data class SettingItem(
    val icon: ImageVector,
    val label: String,
    val value: String
)

data class SettingSection(
    val title: String,
    val items: List<SettingItem>
)

object SettingsRepository {
    fun getSettings() = listOf(
        SettingSection(
            title = "Preferences",
            items = listOf(
                SettingItem(Icons.Default.Notifications, "Notifications", "On"),
                SettingItem(Icons.Default.DarkMode, "Dark Mode", "Off"),
                SettingItem(Icons.Default.Smartphone, "App Version", "v1.0.2")
            )
        ),
        SettingSection(
            title = "Security",
            items = listOf(
                SettingItem(Icons.Default.Security, "Biometric Login", "Enabled"),
                SettingItem(Icons.Default.Lock, "Change PIN", "")
            )
        )
    )
}