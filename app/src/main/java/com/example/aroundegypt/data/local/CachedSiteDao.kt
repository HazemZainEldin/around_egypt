package com.example.aroundegypt.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CachedSiteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(sites: List<CachedSiteEntity>)

    @Query("SELECT * FROM cached_sites")
    suspend fun getAllSites(): List<CachedSiteEntity>

    @Query("DELETE FROM cached_sites")
    suspend fun clear()
}
