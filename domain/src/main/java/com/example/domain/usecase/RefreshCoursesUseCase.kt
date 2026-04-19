package com.example.domain.usecase

import com.example.domain.repository.CoursesRepository

class RefreshCoursesUseCase(
    private val repository: CoursesRepository,
) {
    suspend operator fun invoke() = repository.refreshCourses()
}
