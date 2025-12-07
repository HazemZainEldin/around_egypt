package com.example.aroundegypt.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_sites")
data class CachedSiteEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val image: String?,
    val description: String?,
    val city: String?,
    val category: String?
)
