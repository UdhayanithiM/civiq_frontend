package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.EligibilityResultData
import com.example.civiq.data.model.MockEligibilityResults
import com.example.civiq.ui.navigation.ServiceType
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ResultUiState(
    val isLoading: Boolean = true,
    val data: EligibilityResultData? = null
)

class EligibilityResultViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ResultUiState())
    val uiState: StateFlow<ResultUiState> = _uiState.asStateFlow()

    fun loadResult(type: ServiceType) {
        viewModelScope.launch {
            _uiState.value = ResultUiState(isLoading = true)
            // Simulate processing time
            delay(600)
            val result = MockEligibilityResults.getResult(type)
            _uiState.value = ResultUiState(isLoading = false, data = result)
        }
    }
}