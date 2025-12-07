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

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveMostRecent(sites: List<CachedSiteEntity>)

    @Query("SELECT * FROM cached_sites WHERE isRecommended = 0")
    suspend fun getMostRecent(): List<CachedSiteEntity>

    @Query("DELETE FROM cached_sites WHERE isRecommended = 0")
    suspend fun clearMostRecent()

    @Query("SELECT * FROM cached_sites WHERE id = :id LIMIT 1")
    suspend fun getSiteById(id: String): CachedSiteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveDetails(site: CachedSiteEntity)
}
