package com.example.domain.usecase

import com.example.domain.repository.SessionRepository

class SetLoggedInUseCase(
    private val repository: SessionRepository,
) {
    suspend operator fun invoke(isLoggedIn: Boolean) = repository.setLoggedIn(isLoggedIn)
}
