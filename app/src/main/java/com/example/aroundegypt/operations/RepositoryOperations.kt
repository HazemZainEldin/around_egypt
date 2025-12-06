package com.example.aroundegypt.operations

import com.example.aroundegypt.classes.Site

class SiteRepository {

    private val api = RetrofitClient.siteService

    suspend fun fetchSites(): List<Site> {
        return api.getSites().data
    }

    suspend fun fetchRecommendedSites(): List<Site> {
        return api.getRecommendedSites().data
    }
}