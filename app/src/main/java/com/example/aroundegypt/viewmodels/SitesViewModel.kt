package com.example.aroundegypt.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aroundegypt.classes.Site
import com.example.aroundegypt.operations.SiteRepository
import kotlinx.coroutines.launch

class SitesViewModel: ViewModel() {
    private val repository = SiteRepository()

    private val _sites = MutableLiveData<List<Site>>()
    val sites: LiveData<List<Site>> = _sites

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadSites() {
        _isLoading.value = true

        viewModelScope.launch {
            try {
                val result = repository.fetchSites()
                _sites.value = result
            } catch (e: Exception) {
                // handle error
                _sites.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

}