package com.example.feature.main.adapter

import com.example.domain.model.Course

sealed interface CourseListItem {
    data class CourseCard(val course: Course) : CourseListItem
}
