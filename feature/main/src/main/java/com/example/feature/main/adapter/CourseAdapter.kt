package com.example.feature.main.adapter

import com.example.feature.main.databinding.ItemCourseBinding
import com.hannesdorfmann.adapterdelegates4.AsyncListDifferDelegationAdapter
import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import java.time.format.DateTimeFormatter
import java.util.Locale

class CourseAdapter(
    private val onFavoriteClick: (Int) -> Unit,
) : AsyncListDifferDelegationAdapter<CourseListItem>(CourseDiffCallback) {

    init {
        delegatesManager.addDelegate(courseDelegate(onFavoriteClick))
    }
}

private fun courseDelegate(
    onFavoriteClick: (Int) -> Unit,
) = adapterDelegateViewBinding<CourseListItem.CourseCard, CourseListItem, ItemCourseBinding>(
    { layoutInflater, root -> ItemCourseBinding.inflate(layoutInflater, root, false) },
) {
    bind {
        val course = item.course
        binding.startDateText.text = "Старт ${course.startDate.format(dateFormatter)}"
        binding.titleText.text = course.title
        binding.descriptionText.text = course.description
        binding.priceText.text = "${course.price} ₽"
        binding.ratingText.text = "Рейтинг ${course.rate}"
        binding.publishDateText.text = "Опубликовано ${course.publishDate.format(dateFormatter)}"
        binding.favoriteButton.isChecked = course.isFavorite
        binding.favoriteButton.setOnClickListener {
            onFavoriteClick(course.id)
        }
    }
}

private val dateFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("dd.MM.yyyy", Locale("ru"))
