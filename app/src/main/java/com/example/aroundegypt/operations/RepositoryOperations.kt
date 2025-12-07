package com.example.aroundegypt.operations

import com.example.aroundegypt.classes.Site

class SiteRepository {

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

    //search sites
    suspend fun search(title: String): List<Site> {
        return api.searchExperiences(title).data
    }
}