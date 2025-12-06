package com.example.aroundegypt.viewmodels

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.operations.SiteRepository
import kotlinx.coroutines.launch
import android.util.Log
import com.example.aroundegypt.MyApp
import com.example.aroundegypt.operations.LikeRepository

class SiteViewModel: ViewModel()
{
    private val repository = SiteRepository()

    //most recent sites
    private val _sites = MutableLiveData<List<Site>>()
    val sites: LiveData<List<Site>> = _sites

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    //recommended sites
    private val _recommendedSites = MutableLiveData<List<Site>>()
    val recommendedSites: LiveData<List<Site>> = _recommendedSites

    private val _recommendedLoading = MutableLiveData<Boolean>()
    val recommendedLoading: LiveData<Boolean> = _recommendedLoading

    //single site details
    private val _experience = MutableLiveData<Site?>()
    val experience: LiveData<Site?> = _experience

    private val _experienceLoading = MutableLiveData<Boolean>()
    val experienceLoading: LiveData<Boolean> = _experienceLoading

    //for site likes
    private val likeDao = MyApp.database.likedSiteDao()
    private val likeRepository = LikeRepository(likeDao)

    private val _likedIds = MutableLiveData<Set<String>>(emptySet())
    val likedIds: LiveData<Set<String>> = _likedIds

    init {
        viewModelScope.launch {
            _likedIds.value = likeRepository.getLikedIds()
        }
    }

    //load most recent sites
    fun loadSites()
    {
        _isLoading.value = true

        var result:List<Site> = emptyList()
        viewModelScope.launch {
            try {
                result = repository.fetchSites()
                _sites.value = result
            } catch (e: Exception) {
                // handle error
                Log.e("SiteViewModel", "Failed to load sites", e)
                Log.e("SiteViewModel", "Failed to load sites" + result, e)
                _sites.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    //recommended sites
    fun loadRecommendedSites()
    {
        _recommendedLoading.value = true
        viewModelScope.launch {
            try {
                _recommendedSites.value = repository.fetchRecommendedSites()
            } catch (e: Exception) {
                // handle error
                Log.e("SiteViewModel", "Failed to load Recommended sites", e)
                Log.e("SiteViewModel", "Failed to load Recommended sites", e)
                _recommendedSites.value = emptyList()
            } finally {
                _recommendedLoading.value = false
            }
        }
    }

    //single experience details
    fun loadExperience(id: String) {
        _experienceLoading.value = true
        viewModelScope.launch {
            try {
                _experience.value = repository.fetchExperienceById(id)
            } catch (e: Exception) {
                _experience.value = null
            } finally {
                _experienceLoading.value = false
            }
        }
    }

    //like sites action
//    fun likeSite(context: Context, id: String) {
//        // Save locally FIRST to update UI instantly
//        LikesStorage.setLiked(context, id)
//
//        // Update LiveData
//        val updated = _likedIds.value!!.toMutableSet()
//        updated.add(id)
//        _likedIds.value = updated
//
//        // Try API call (no need to handle errors since offline like is allowed)
//        viewModelScope.launch {
//            try {
//                repository.likeSite(id)
//            } catch (e: Exception) {
//                // ignore — offline mode allowed
//            }
//        }
//    }

    fun likeSite(id: String) {
        viewModelScope.launch {

            // 1. Store like offline in Room immediately
            likeRepository.likeSite(id)

            // 2. Update LiveData so UI updates instantly
            val updated = _likedIds.value!!.toMutableSet()
            updated.add(id)
            _likedIds.value = updated

            // 3. Try sync with API (ignore failures, sync later via WorkManager)
            try {
                repository.likeSite(id)
            } catch (e: Exception) {
                // Offline: WorkManager will sync later
            }
        }
    }

}