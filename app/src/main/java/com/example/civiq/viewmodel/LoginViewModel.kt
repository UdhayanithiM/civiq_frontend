package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.LoginRequest
import com.example.civiq.data.model.SessionManager
import com.example.civiq.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val pass: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    // --- UI Actions ---
    fun onEmailChange(newValue: String) {
        _uiState.value = _uiState.value.copy(email = newValue, error = null)
    }

    fun onPasswordChange(newValue: String) {
        _uiState.value = _uiState.value.copy(pass = newValue, error = null)
    }

    fun togglePasswordVisibility() {
        _uiState.value = _uiState.value.copy(isPasswordVisible = !_uiState.value.isPasswordVisible)
    }

    // --- Login Logic ---
    fun login(onSuccess: () -> Unit) {
        val currentState = _uiState.value

        if (currentState.email.isBlank() || currentState.pass.isBlank()) {
            _uiState.value = currentState.copy(error = "Please enter email and password")
            return
        }

        viewModelScope.launch {
            _uiState.value = currentState.copy(isLoading = true, error = null)

            try {
                // Call Python Backend
                val response = RetrofitClient.api.login(
                    LoginRequest(currentState.email, currentState.pass)
                )

                if (response.isSuccessful && response.body() != null) {
                    val user = response.body()!!

                    // Update Session
                    println("Login Success: ${user.name} (ID: ${user.id})")
                    SessionManager.currentUserId = user.id
                    SessionManager.currentUserName = user.name

                    _uiState.value = currentState.copy(isLoading = false)
                    onSuccess()
                } else {
                    _uiState.value = currentState.copy(
                        isLoading = false,
                        error = "Login failed: Incorrect email or password"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = currentState.copy(
                    isLoading = false,
                    error = "Network error: Is backend running?"
                )
            }
        }
    }
}