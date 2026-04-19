package com.example.feature.auth.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.SetLoggedInUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AuthViewModel(
    private val setLoggedInUseCase: SetLoggedInUseCase,
) : ViewModel() {

    private val email = MutableStateFlow("")
    private val password = MutableStateFlow("")

    val state: StateFlow<AuthUiState> = combine(email, password) { emailValue, passwordValue ->
        AuthUiState(
            email = emailValue,
            password = passwordValue,
            isLoginEnabled = isValidEmail(emailValue) && passwordValue.isNotBlank(),
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AuthUiState(),
    )

    fun onEmailChanged(value: String) {
        email.value = value.filterNot { it in '\u0400'..'\u04FF' }
    }

    fun onPasswordChanged(value: String) {
        password.value = value
    }

    fun onLoginClick() {
        if (!state.value.isLoginEnabled) return
        viewModelScope.launch {
            setLoggedInUseCase(true)
        }
    }

    private fun isValidEmail(value: String): Boolean {
        val regex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return value.matches(regex)
    }
}

data class AuthUiState(
    val email: String = "",
    val password: String = "",
    val isLoginEnabled: Boolean = false,
)
