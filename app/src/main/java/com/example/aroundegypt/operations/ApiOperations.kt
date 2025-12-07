package com.example.aroundegypt.operations

import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.utils.ApiConstants
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

data class ApiResponse(
    val meta: Meta,
    val data: List<Site>
)

data class Meta(
    val code: Int,
    val errors: List<String>
)

data class ExperienceResponse(
    val meta: Meta,
    val data: Site
)

interface SiteService
{
    //most recent sites
    @GET("experiences")
    suspend fun getSites(): ApiResponse

    //recommended sites
    @GET("experiences")
    suspend fun getRecommendedSites(@Query("filter[recommended]") recommended: Boolean = true): ApiResponse

    //single site
    @GET("experiences/{id}")
    suspend fun getExperienceById(@Path("id") id: String): ExperienceResponse

    //like site action
    @POST("experiences/{id}/like")
    suspend fun likeExperience(@Path("id") id: String): Response<Unit>

    //Search API
    @GET("api/v2/experiences")
    suspend fun searchExperiences(@Query("filter[title]") title: String): ApiResponse
}

object RetrofitClient
{
    private const val BASE_URL = ApiConstants.API_DOMAIN
    val siteService: SiteService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SiteService::class.java)
    }
}