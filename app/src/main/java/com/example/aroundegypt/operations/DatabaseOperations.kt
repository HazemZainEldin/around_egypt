package com.example.aroundegypt.operations

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase

@Entity(tableName = "liked_sites")
data class LikedSite(
    @PrimaryKey val siteId: String,
    val likedAt: Long = System.currentTimeMillis()
)

@Dao
interface LikedSiteDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(likedSite: LikedSite)

    @Query("SELECT siteId FROM liked_sites")
    suspend fun getAllLikedIds(): List<String>

    @Query("SELECT EXISTS(SELECT 1 FROM liked_sites WHERE siteId = :id)")
    suspend fun isLiked(id: String): Boolean
}

@Database(
    entities = [LikedSite::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun likedSiteDao(): LikedSiteDao
}