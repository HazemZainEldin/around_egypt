package com.example.aroundegypt.operations

import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.utils.ApiConstants
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

data class ApiResponse(
    val meta: Meta,
    val data: List<Site>
)

data class Meta(
    val code: Int,
    val errors: List<String>
)

interface SiteService {
    @GET("experiences")
    suspend fun getSites(): ApiResponse
}

object RetrofitClient {

    private const val BASE_URL = ApiConstants.API_DOMAIN
    val siteService: SiteService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SiteService::class.java)
    }
}