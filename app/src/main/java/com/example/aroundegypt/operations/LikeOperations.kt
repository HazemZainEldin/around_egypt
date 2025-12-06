package com.example.aroundegypt.operations
import android.content.Context

//object LikesStorage {
//
//    private const val PREF_NAME = "liked_sites"
//
//    fun isLiked(context: Context, id: String): Boolean {
//        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
//        return prefs.getBoolean(id, false)
//    }
//
//    fun setLiked(context: Context, id: String) {
//        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
//        prefs.edit().putBoolean(id, true).apply()
//    }
//}

class LikeRepository(private val dao: LikedSiteDao) {

    suspend fun likeSite(id: String) {
        dao.insert(LikedSite(id))
    }

    suspend fun getLikedIds(): Set<String> {
        return dao.getAllLikedIds().toSet()
    }

    suspend fun isLiked(id: String): Boolean {
        return dao.isLiked(id)
    }
}