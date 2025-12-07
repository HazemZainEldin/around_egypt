package com.example.aroundegypt.operations

import com.example.aroundegypt.classes.City
import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.classes.cityName
import com.example.aroundegypt.data.local.AppDatabase
import com.example.aroundegypt.data.local.CachedSiteEntity

class RepositoryOperations (private val db: AppDatabase)
{
    private val api = RetrofitClient.siteService

    //most recent sites
    suspend fun fetchSites(): List<Site> {
        return api.getSites().data
    }

    //recommended sites
    suspend fun fetchRecommendedSites(): List<Site> {
        return api.getRecommendedSites().data
    }

    //single site
    suspend fun fetchExperienceById(id: String): Site {
        return api.getExperienceById(id).data
    }

    //like site action
    suspend fun likeSite(id: String) {
        api.likeExperience(id)
    }

    suspend fun searchExperiences(query: String): List<Site> {
        return api.searchSites(query).data
    }

    //save recommended sites offline
    suspend fun cacheRecommendedSites(sites: List<Site>) {
        val entities = sites.map {
            CachedSiteEntity(
                id = it.id,
                title = it.title ?: "",
                cover_photo = it.cover_photo,
                detailed_description = it.detailed_description,
                description = it.description,
                city = it.cityName(),
                views_no = it.views_no,
                likes_no = it.likes_no
            )
        }

        db.cachedSiteDao().clear()
        db.cachedSiteDao().insertAll(entities)
    }

    suspend fun loadCachedRecommendedSites(): List<Site> {
        return db.cachedSiteDao().getAllSites().map {
            Site(
                id = it.id,
                title = it.title,
                cover_photo = it.cover_photo,
                detailed_description = it.detailed_description,
                description = it.description,
                city = it.city as City?,
                views_no = it.views_no,
                likes_no = it.likes_no
            )
        }
    }

}