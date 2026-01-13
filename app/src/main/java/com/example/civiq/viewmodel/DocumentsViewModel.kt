package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import com.example.civiq.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class DocumentsUiState(
    val documents: List<DocumentItem> = DocumentsRepository.getDocuments(),
    val filteredDocuments: List<DocumentItem> = DocumentsRepository.getDocuments(),
    val checklist: List<ChecklistItem> = DocumentsRepository.getChecklist(),
    val searchQuery: String = ""
)

class DocumentsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DocumentsUiState())
    val uiState: StateFlow<DocumentsUiState> = _uiState.asStateFlow()

    fun onSearch(query: String) {
        val filtered = _uiState.value.documents.filter {
            it.title.contains(query, true) || it.number.contains(query, true)
        }
        _uiState.value = _uiState.value.copy(searchQuery = query, filteredDocuments = filtered)
    }

    fun toggleChecklist(id: String) {
        val updatedList = _uiState.value.checklist.map {
            if (it.id == id) it.copy(isChecked = !it.isChecked) else it
        }
        _uiState.value = _uiState.value.copy(checklist = updatedList)
    }
}