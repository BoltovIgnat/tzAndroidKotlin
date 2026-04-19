package com.example.coursesapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.usecase.ObserveIsLoggedInUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AppRootViewModel(
    observeIsLoggedInUseCase: ObserveIsLoggedInUseCase,
) : ViewModel() {
    val isLoggedIn: StateFlow<Boolean> = observeIsLoggedInUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = false,
        )
}
