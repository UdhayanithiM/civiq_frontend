package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.SessionManager
import com.example.civiq.data.repository.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = true,
    val stats: List<DashboardStat> = emptyList(),
    val activities: List<ActivityItem> = emptyList(),
    val eligibleServices: List<EligibleService> = emptyList(),
    val userName: String = "Citizen" // Defaults to "Citizen" until loaded
)

class HomeViewModel : ViewModel() {
    private val repository: HomeRepository = HomeRepositoryImpl()

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    fun refreshUserName() {
        // Updates the name from the SessionManager (set during Login/Profile fetch)
        _uiState.value = _uiState.value.copy(userName = SessionManager.currentUserName)
    }

    private fun loadDashboard() {
        viewModelScope.launch {
            // Update name immediately
            refreshUserName()

            // In a real app, use async/await for parallel fetching.
            // For now, we collect flows sequentially from our Mock Repository.

            launch {
                repository.getDashboardStats().collect {
                    _uiState.value = _uiState.value.copy(stats = it)
                }
            }

            launch {
                repository.getRecentActivity().collect {
                    _uiState.value = _uiState.value.copy(activities = it)
                }
            }

            launch {
                repository.getEligibleServices().collect {
                    _uiState.value = _uiState.value.copy(eligibleServices = it, isLoading = false)
                }
            }
        }
    }
}