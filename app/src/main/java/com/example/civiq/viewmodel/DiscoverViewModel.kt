package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import com.example.civiq.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class DiscoverUiState(
    val trending: List<TrendingService> = DiscoverRepository.getTrending(),
    val actions: List<QuickAction> = DiscoverRepository.getQuickActions(),
    val tips: List<TipGuide> = DiscoverRepository.getTips(),
    val stories: List<SuccessStory> = DiscoverRepository.getStories()
)

class DiscoverViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DiscoverUiState())
    val uiState: StateFlow<DiscoverUiState> = _uiState.asStateFlow()
}