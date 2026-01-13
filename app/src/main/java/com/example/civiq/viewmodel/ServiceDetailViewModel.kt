package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.ServiceData
import com.example.civiq.data.model.ServiceRepository
import com.example.civiq.ui.navigation.ServiceType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ServiceDetailViewModel : ViewModel() {
    private val _service = MutableStateFlow<ServiceData?>(null)
    val service: StateFlow<ServiceData?> = _service.asStateFlow()

    fun loadService(type: ServiceType) {
        viewModelScope.launch {
            _service.value = ServiceRepository.getService(type)
        }
    }
}