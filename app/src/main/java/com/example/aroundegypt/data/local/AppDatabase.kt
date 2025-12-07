package com.example.aroundegypt.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.aroundegypt.data.local.CachedSiteDao
import com.example.aroundegypt.data.local.CachedSiteEntity

@Database(
    entities = [CachedSiteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun cachedSiteDao(): CachedSiteDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "around_egypt.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
