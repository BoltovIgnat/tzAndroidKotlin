package com.example.domain.repository

import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    fun observeIsLoggedIn(): Flow<Boolean>
    suspend fun setLoggedIn(isLoggedIn: Boolean)
}
