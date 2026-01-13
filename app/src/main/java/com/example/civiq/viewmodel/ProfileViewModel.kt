package com.example.civiq.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.*
import com.example.civiq.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// UI State Definition
data class ProfileUiState(
    // We use the User model from our API now
    val user: User = User(
        id = "0",
        name = "Loading...",
        email = "",
        phone = "",
        initials = "..",
        isVerified = false,
        completionPercent = 0
    ),
    val showSensitiveInfo: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    // These remain Mock/Static for now as requested
    val stats: List<ProfileStat> = emptyList(),
    val verifications: List<VerificationItem> = emptyList(),
    val recommendations: List<Recommendation> = emptyList(),
    val menuItems: List<MenuItem> = emptyList()
)

class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
        loadProfile()
        loadStaticUI() // Loads the menus/stats which are still frontend-only
    }

    private fun loadProfile() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                // FETCH REAL DATA FROM PYTHON BACKEND
                // We use the ID stored in our simple SessionManager
                val response = RetrofitClient.api.getProfile(SessionManager.currentUserId)

                if (response.isSuccessful && response.body() != null) {
                    val apiUser = response.body()!!

                    // Update Session Name (for Home Screen usage)
                    SessionManager.currentUserName = apiUser.name

                    _uiState.value = _uiState.value.copy(
                        user = apiUser,
                        isLoading = false
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Failed to load profile: ${response.code()}"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Network error: ${e.message}"
                )
            }
        }
    }

    fun toggleSensitiveInfo() {
        _uiState.value = _uiState.value.copy(showSensitiveInfo = !_uiState.value.showSensitiveInfo)
    }

    // Load the static UI elements (Menu, Stats) that aren't in the Python backend yet
    private fun loadStaticUI() {
        val stats = listOf(
            ProfileStat("Applications", "12", Icons.Default.Description, 0xFF2563EB), // Blue
            ProfileStat("Time Saved", "8.5h", Icons.Default.Schedule, 0xFF16A34A), // Green
            ProfileStat("Services", "7", Icons.Default.TrendingUp, 0xFF9333EA) // Purple
        )

        val verifications = listOf(
            VerificationItem("Email", true, Icons.Default.Email),
            VerificationItem("Phone", true, Icons.Default.Phone), // We assume Phone is verified for now
            VerificationItem("ID", true, Icons.Default.CreditCard),
            VerificationItem("Address", false, Icons.Default.Security)
        )

        val recommendations = listOf(
            Recommendation("Tax Filing Deadline", "File before April 15", true, "property-tax"),
            Recommendation("License Renewal", "Expires in 2 months", false, "dl-renewal")
        )

        val menu = listOf(
            MenuItem("Application History", Icons.Default.History, null, "history"),
            MenuItem("Saved Services", Icons.Default.Bookmark, null, "saved"),
            MenuItem("Notifications", Icons.Default.Notifications, "2", "notifications"),
            MenuItem("Settings", Icons.Default.Settings, null, "settings"),
            MenuItem("Help & Support", Icons.Default.Help, null, "help"),
            MenuItem("Language", Icons.Default.Language, null, "language")
        )

        _uiState.value = _uiState.value.copy(
            stats = stats,
            verifications = verifications,
            recommendations = recommendations,
            menuItems = menu
        )
    }
}