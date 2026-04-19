package com.example.feature.main.adapter

import androidx.recyclerview.widget.DiffUtil

object CourseDiffCallback : DiffUtil.ItemCallback<CourseListItem>() {
    override fun areItemsTheSame(oldItem: CourseListItem, newItem: CourseListItem): Boolean {
        return when {
            oldItem is CourseListItem.CourseCard && newItem is CourseListItem.CourseCard ->
                oldItem.course.id == newItem.course.id

            else -> false
        }
    }

    override fun areContentsTheSame(oldItem: CourseListItem, newItem: CourseListItem): Boolean {
        return oldItem == newItem
    }
}
