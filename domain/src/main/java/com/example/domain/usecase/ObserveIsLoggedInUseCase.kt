package com.example.domain.usecase

import com.example.domain.repository.SessionRepository
import kotlinx.coroutines.flow.Flow

class ObserveIsLoggedInUseCase(
    private val repository: SessionRepository,
) {
    operator fun invoke(): Flow<Boolean> = repository.observeIsLoggedIn()
}
