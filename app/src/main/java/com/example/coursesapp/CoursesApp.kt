package com.example.coursesapp

import com.example.data.di.dataModule
import com.example.feature.auth.di.authModule
import com.example.feature.main.di.mainFeatureModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class CoursesApp : android.app.Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@CoursesApp)
            modules(
                appModule,
                dataModule,
                authModule,
                mainFeatureModule,
            )
        }
    }
}
