package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import com.example.civiq.data.model.SessionManager
import com.example.civiq.data.model.SettingSection
import com.example.civiq.data.model.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel : ViewModel() {
    private val _settings = MutableStateFlow<List<SettingSection>>(emptyList())
    val settings: StateFlow<List<SettingSection>> = _settings.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        _settings.value = SettingsRepository.getSettings()
    }

    fun logout() {
        // Clear the session data
        SessionManager.currentUserId = ""
        SessionManager.currentUserName = ""

        // In a real app, you would also clear SharedPreferences/DataStore tokens here.
        // SessionManager.clearSavedAuthToken()
    }
}