package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import com.example.civiq.data.model.CatalogRepository
import com.example.civiq.data.model.CatalogService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SearchViewModel : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<CatalogService>>(emptyList())
    val searchResults: StateFlow<List<CatalogService>> = _searchResults.asStateFlow()

    fun onQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
        _searchResults.value = CatalogRepository.searchServices(newQuery)
    }

    fun clearSearch() {
        onQueryChange("")
    }
}