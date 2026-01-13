package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.EligibilityRepository
import com.example.civiq.data.model.Question
import com.example.civiq.ui.navigation.ServiceType
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EligibilityUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val answers: Map<Int, String> = emptyMap(),
    val progress: Float = 0f
)

sealed class EligibilityEffect {
    data object NavigateToResult : EligibilityEffect()
}

class EligibilityViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(EligibilityUiState())
    val uiState: StateFlow<EligibilityUiState> = _uiState.asStateFlow()

    // One-time events (Navigation)
    private val _effect = MutableSharedFlow<EligibilityEffect>()
    val effect: SharedFlow<EligibilityEffect> = _effect

    fun loadQuestions(type: ServiceType) {
        val questions = EligibilityRepository.getQuestions(type)
        _uiState.value = EligibilityUiState(
            questions = questions,
            progress = 1f / questions.size
        )
    }

    fun submitAnswer(answer: String) {
        val currentState = _uiState.value
        val nextIndex = currentState.currentIndex + 1
        val totalQuestions = currentState.questions.size

        // Save answer
        val newAnswers = currentState.answers.toMutableMap()
        newAnswers[currentState.currentIndex] = answer

        if (nextIndex < totalQuestions) {
            // Move to next question with a slight delay for UX
            viewModelScope.launch {
                delay(300)
                _uiState.value = currentState.copy(
                    answers = newAnswers,
                    currentIndex = nextIndex,
                    progress = (nextIndex + 1).toFloat() / totalQuestions
                )
            }
        } else {
            // Finished
            viewModelScope.launch {
                delay(500)
                _effect.emit(EligibilityEffect.NavigateToResult)
            }
        }
    }
}