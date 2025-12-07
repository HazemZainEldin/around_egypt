package com.example.aroundegypt.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CachedSiteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveRecommended(sites: List<CachedSiteEntity>)

    @Query("SELECT * FROM cached_sites WHERE isRecommended = 1")
    suspend fun getRecommended(): List<CachedSiteEntity>

    @Query("DELETE FROM cached_sites WHERE isRecommended = 1")
    suspend fun clearRecommended()
}
