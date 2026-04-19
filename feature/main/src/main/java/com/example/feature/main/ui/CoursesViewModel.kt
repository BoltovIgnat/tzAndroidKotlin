package com.example.feature.main.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.domain.model.Course
import com.example.domain.usecase.ObserveCoursesUseCase
import com.example.domain.usecase.RefreshCoursesUseCase
import com.example.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CoursesViewModel(
    observeCoursesUseCase: ObserveCoursesUseCase,
    private val refreshCoursesUseCase: RefreshCoursesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
) : ViewModel() {

    private val isLoading = MutableStateFlow(true)
    private val error = MutableStateFlow<String?>(null)
    private val sortDescending = MutableStateFlow(false)

    val state: StateFlow<CoursesUiState> = combine(
        observeCoursesUseCase(),
        isLoading,
        error,
        sortDescending,
    ) { courses, loading, errorMessage, isSorted ->
        CoursesUiState(
            courses = if (isSorted) courses.sortedByDescending { it.publishDate } else courses,
            isLoading = loading,
            error = errorMessage,
            isSorted = isSorted,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CoursesUiState(isLoading = true),
    )

    init {
        refresh()
    }

    fun sortByPublishDate() {
        sortDescending.value = true
    }

    fun onFavoriteClick(courseId: Int) {
        viewModelScope.launch {
            toggleFavoriteUseCase(courseId)
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            isLoading.value = true
            error.value = null
            runCatching { refreshCoursesUseCase() }
                .onFailure { error.value = it.message ?: "Не удалось загрузить курсы" }
            isLoading.value = false
        }
    }
}

data class CoursesUiState(
    val courses: List<Course> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSorted: Boolean = false,
)
