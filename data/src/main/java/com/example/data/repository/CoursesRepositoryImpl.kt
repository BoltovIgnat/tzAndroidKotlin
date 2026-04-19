package com.example.data.repository

import com.example.data.db.FavoriteCourseDao
import com.example.data.db.FavoriteCourseEntity
import com.example.data.network.CourseDto
import com.example.data.network.CoursesApi
import com.example.domain.model.Course
import com.example.domain.repository.CoursesRepository
import java.time.LocalDate
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class CoursesRepositoryImpl(
    private val api: CoursesApi,
    private val favoriteCourseDao: FavoriteCourseDao,
) : CoursesRepository {

    private val remoteCourses = MutableStateFlow<List<CourseDto>>(emptyList())
    private val favoriteOverrides = MutableStateFlow<Map<Int, Boolean>>(emptyMap())
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    init {
        scope.launch {
            favoriteCourseDao.observeFavorites().collect { favorites ->
                favoriteOverrides.value = favorites.associate { it.courseId to it.isFavorite }
            }
        }
    }

    override fun observeCourses(): Flow<List<Course>> {
        return combine(remoteCourses.asStateFlow(), favoriteOverrides.asStateFlow()) { courses, favorites ->
            courses.map { course ->
                course.toDomain(
                    isFavorite = favorites[course.id] ?: course.hasLike,
                )
            }
        }
    }

    override fun observeFavoriteCourses(): Flow<List<Course>> {
        return observeCourses().map { courses -> courses.filter { it.isFavorite } }
    }

    override suspend fun refreshCourses() {
        remoteCourses.value = api.getCourses().courses
    }

    override suspend fun toggleFavorite(courseId: Int) {
        val currentCourse = observeCoursesSnapshot().firstOrNull { it.id == courseId } ?: return
        favoriteCourseDao.insert(
            FavoriteCourseEntity(
                courseId = courseId,
                isFavorite = !currentCourse.isFavorite,
            ),
        )
    }

    private fun observeCoursesSnapshot(): List<Course> {
        return remoteCourses.value.map { course ->
            course.toDomain(
                isFavorite = favoriteOverrides.value[course.id] ?: course.hasLike,
            )
        }
    }

    private fun CourseDto.toDomain(isFavorite: Boolean): Course {
        return Course(
            id = id,
            title = title,
            description = description,
            price = price,
            rate = rate,
            startDate = LocalDate.parse(startDate),
            publishDate = LocalDate.parse(publishDate),
            isFavorite = isFavorite,
        )
    }
}
