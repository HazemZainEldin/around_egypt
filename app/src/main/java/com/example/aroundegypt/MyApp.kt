package com.example.aroundegypt

import android.app.Application
import androidx.room.Room
import coil.Coil
import coil.ImageLoader
import coil.disk.DiskCache
import coil.request.CachePolicy
import com.example.aroundegypt.data.local.AppDatabase

class MyApp : Application() {

    companion object {
        lateinit var database: AppDatabase
            private set
    }

    override fun onCreate() {
        super.onCreate()

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "around_egypt.db"
        ).build()

        val imageLoader = ImageLoader.Builder(this)
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("coil_images"))
                    .maxSizePercent(0.02) // 2% of device storage
                    .build()
            }
            .networkCachePolicy(CachePolicy.ENABLED)   // Save network images
            .diskCachePolicy(CachePolicy.ENABLED)      // Allow disk cache use
            .respectCacheHeaders(false)                // Force caching even if API doesn't allow it
            .build()

        Coil.setImageLoader(imageLoader)
    }
}
