package com.example.aroundegypt

import android.app.Application
import androidx.room.Room
import com.example.aroundegypt.data.local.AppDatabase

class MyApp : Application() {

    lateinit var db: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "around_egypt_db"
        ).build()
    }
}
