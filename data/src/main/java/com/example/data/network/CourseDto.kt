package com.example.data.network

import com.squareup.moshi.Json

data class CourseDto(
    val id: Int,
    val title: String,
    @Json(name = "text")
    val description: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String,
)
