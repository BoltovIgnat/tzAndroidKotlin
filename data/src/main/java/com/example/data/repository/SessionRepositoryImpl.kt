package com.example.data.repository

import android.content.Context
import com.example.domain.repository.SessionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class SessionRepositoryImpl(
    context: Context,
) : SessionRepository {

    private val preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val state = MutableStateFlow(preferences.getBoolean(KEY_LOGGED_IN, false))

    override fun observeIsLoggedIn(): Flow<Boolean> = state.asStateFlow()

    override suspend fun setLoggedIn(isLoggedIn: Boolean) {
        preferences.edit().putBoolean(KEY_LOGGED_IN, isLoggedIn).apply()
        state.value = isLoggedIn
    }

    private companion object {
        const val PREFS_NAME = "session_prefs"
        const val KEY_LOGGED_IN = "key_logged_in"
    }
}
