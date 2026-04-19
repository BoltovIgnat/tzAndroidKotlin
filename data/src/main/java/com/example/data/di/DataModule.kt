package com.example.data.di

import androidx.room.Room
import com.example.data.db.AppDatabase
import com.example.data.network.CoursesApi
import com.example.data.network.MockCoursesInterceptor
import com.example.data.repository.CoursesRepositoryImpl
import com.example.data.repository.SessionRepositoryImpl
import com.example.domain.repository.CoursesRepository
import com.example.domain.repository.SessionRepository
import com.example.domain.usecase.ObserveCoursesUseCase
import com.example.domain.usecase.ObserveFavoriteCoursesUseCase
import com.example.domain.usecase.ObserveIsLoggedInUseCase
import com.example.domain.usecase.RefreshCoursesUseCase
import com.example.domain.usecase.SetLoggedInUseCase
import com.example.domain.usecase.ToggleFavoriteUseCase
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

val dataModule: Module = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDatabase::class.java,
            "courses_database",
        ).build()
    }
    single { get<AppDatabase>().favoriteCourseDao() }
    single { MockCoursesInterceptor(androidContext()) }
    single {
        OkHttpClient.Builder()
            .addInterceptor(get<MockCoursesInterceptor>())
            .build()
    }
    single {
        Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }
    single {
        Retrofit.Builder()
            .baseUrl("https://courses.mock/")
            .client(get())
            .addConverterFactory(MoshiConverterFactory.create(get<Moshi>()))
            .build()
    }
    single<CoursesApi> { get<Retrofit>().create(CoursesApi::class.java) }

    single<CoursesRepository> { CoursesRepositoryImpl(get(), get()) }
    single<SessionRepository> { SessionRepositoryImpl(androidContext()) }

    factory { ObserveCoursesUseCase(get()) }
    factory { ObserveFavoriteCoursesUseCase(get()) }
    factory { RefreshCoursesUseCase(get()) }
    factory { ToggleFavoriteUseCase(get()) }
    factory { ObserveIsLoggedInUseCase(get()) }
    factory { SetLoggedInUseCase(get()) }
}
