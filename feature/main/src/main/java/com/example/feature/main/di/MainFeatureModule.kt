package com.example.feature.main.di

import com.example.feature.main.ui.CoursesViewModel
import com.example.feature.main.ui.FavoritesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val mainFeatureModule = module {
    viewModel { CoursesViewModel(get(), get(), get()) }
    viewModel { FavoritesViewModel(get(), get(), get()) }
}
