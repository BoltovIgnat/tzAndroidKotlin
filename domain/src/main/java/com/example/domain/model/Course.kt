package com.example.domain.model

import java.time.LocalDate

data class Course(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val rate: String,
    val startDate: LocalDate,
    val publishDate: LocalDate,
    val isFavorite: Boolean,
)
