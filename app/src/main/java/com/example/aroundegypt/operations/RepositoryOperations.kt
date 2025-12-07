package com.example.aroundegypt.operations

import android.content.Context
import android.util.Log
import com.example.aroundegypt.data.local.AppDatabase
import com.example.aroundegypt.classes.City
import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.classes.cityName
import com.example.aroundegypt.data.local.CachedSiteEntity

class RepositoryOperations (context: Context)
{
    private val api = RetrofitClient.siteService
    private val db = AppDatabase.getInstance(context)
    private val cacheDao = db.cachedSiteDao()

    //most recent sites
    suspend fun fetchSites(): List<Site> {
//        return api.getSites().data
        return try {
        val apiList = api.getSites().data

        // convert API → Cache
        val cached = apiList.map {
            CachedSiteEntity(
                id = it.id,
                title = it.title ?: "",
                cover_photo = it.cover_photo,
                detailed_description = it.detailed_description,
                description = it.description,
//                city = it.cityName(),
//                city = it.city?.name,
                city = "",
                views_no = it.views_no,
                likes_no = it.likes_no,
                isRecommended = false
            )
        }

        cacheDao.clearMostRecent()
        cacheDao.saveMostRecent(cached)

        apiList
    } catch (e: Exception) {
    cacheDao.getMostRecent().map {
        Site(
            id = it.id,
            title = it.title,
            cover_photo = it.cover_photo,
            detailed_description = it.detailed_description,
            description = it.description,
//                    city = it.city as City?,
            views_no = it.views_no,
            likes_no = it.likes_no
        )
    }
}

    }

    suspend fun fetchRecommendedSites(): List<Site> {
        return try {
            val apiList = api.getRecommendedSites().data

            // convert API → Cache
            val cached = apiList.map {
                CachedSiteEntity(
                    id = it.id,
                    title = it.title ?: "",
                    cover_photo = it.cover_photo,
                    detailed_description = it.detailed_description,
                    description = it.description,
//                    city = it.cityName(),
//                    city = it.city?.name,
                    city = "",
                    views_no = it.views_no,
                    likes_no = it.likes_no,
                    isRecommended = true
                )
            }

            cacheDao.clearRecommended()
            cacheDao.saveRecommended(cached)

            apiList
        } catch (e: Exception) {
            cacheDao.getRecommended().map {
                Site(
                    id = it.id,
                    title = it.title,
                    cover_photo = it.cover_photo,
                    detailed_description = it.detailed_description,
                    description = it.description,
//                    city = it.city as City?,
                    views_no = it.views_no,
                    likes_no = it.likes_no
                )
            }
        }
    }


    //single site
    suspend fun fetchExperienceById(id: String): Site? {
//        return api.getExperienceById(id).data
        return try {
            val online = api.getExperienceById(id).data

            if (online != null) {
                cacheDao.saveDetails(
                    CachedSiteEntity(
                        cacheId = 0,
                        id = online.id,
                        title = online.title ?: "",
                        description = online.description,
                        detailed_description = online.detailed_description,
                        cover_photo = online.cover_photo,
//                        city = online.city?.name,
                        city = "",
                        likes_no = online.likes_no,
                        views_no = online.views_no,
                        isRecommended = false
                    )
                )
            }

            online
        } catch (e: Exception) {
            cacheDao.getSiteById(id)?.let { cached ->
                Site(
                    id = cached.id,
                    title = cached.title,
                    description = cached.description,
                    detailed_description = cached.detailed_description,
                    cover_photo = cached.cover_photo,
//                    city = cached.city as City?,
                    views_no = cached.views_no,
                    likes_no = cached.likes_no
                )
            }
        }
    }

    //like site action
    suspend fun likeSite(id: String) {
        api.likeExperience(id)
    }

    suspend fun searchExperiences(query: String): List<Site> {
        return api.searchSites(query).data
    }

}