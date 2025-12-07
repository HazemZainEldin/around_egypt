package com.example.aroundegypt.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_sites")
data class CachedSiteEntity(
    @PrimaryKey(autoGenerate = true) val cacheId: Int = 0,
    val id: String,
    val title: String,
    val cover_photo: String?,
    val detailed_description: String?,
    val description: String?,
    val city: String?,
    val views_no: Int,
    val likes_no: Int,
    val isRecommended: Boolean = false
)
