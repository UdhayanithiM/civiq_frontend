package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.SignupRequest
import com.example.civiq.data.remote.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class SignupUiState(
    val fullName: String = "",
    val email: String = "",
    val phone: String = "", // Added Phone field for Backend
    val pass: String = "",
    val confirmPass: String = "",
    val isPassVisible: Boolean = false,
    val isConfirmPassVisible: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)

class SignupViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    // Input Handlers
    fun onNameChange(v: String) { _uiState.value = _uiState.value.copy(fullName = v, error = null) }
    fun onEmailChange(v: String) { _uiState.value = _uiState.value.copy(email = v, error = null) }
    fun onPhoneChange(v: String) { _uiState.value = _uiState.value.copy(phone = v, error = null) }
    fun onPassChange(v: String) { _uiState.value = _uiState.value.copy(pass = v, error = null) }
    fun onConfirmPassChange(v: String) { _uiState.value = _uiState.value.copy(confirmPass = v, error = null) }

    // Visibility Toggles
    fun togglePassVisibility() {
        _uiState.value = _uiState.value.copy(isPassVisible = !_uiState.value.isPassVisible)
    }

    fun toggleConfirmPassVisibility() {
        _uiState.value = _uiState.value.copy(isConfirmPassVisible = !_uiState.value.isConfirmPassVisible)
    }

    fun signup(onSuccess: () -> Unit) {
        val state = _uiState.value

        // 1. Validation
        if (state.fullName.isBlank() || state.email.isBlank() || state.phone.isBlank()) {
            _uiState.value = state.copy(error = "All fields are required")
            return
        }
        if (state.pass.length < 6) {
            _uiState.value = state.copy(error = "Password must be at least 6 characters")
            return
        }
        if (state.pass != state.confirmPass) {
            _uiState.value = state.copy(error = "Passwords do not match")
            return
        }

        // 2. API Call (Real Backend)
        viewModelScope.launch {
            _uiState.value = state.copy(isLoading = true, error = null)

            try {
                val request = SignupRequest(
                    name = state.fullName,
                    email = state.email,
                    password = state.pass,
                    phone = state.phone
                )

                val response = RetrofitClient.api.signup(request)

                if (response.isSuccessful && response.body() != null) {
                    val user = response.body()!!
                    println("Signup Success: ${user.name} (${user.id})")

                    // Optional: Save user.id to session manager here

                    _uiState.value = state.copy(isLoading = false)
                    onSuccess()
                } else {
                    val errorMsg = response.errorBody()?.string() ?: "Signup failed"
                    _uiState.value = state.copy(isLoading = false, error = "Error: ${response.code()}")
                }
            } catch (e: Exception) {
                _uiState.value = state.copy(
                    isLoading = false,
                    error = "Network error: ${e.localizedMessage}. Is the backend running?"
                )
            }
        }
    }
}