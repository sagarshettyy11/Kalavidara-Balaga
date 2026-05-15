package com.kalavidarabalaga.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kalavidarabalaga.KalavidaraApp
import com.kalavidarabalaga.data.db.entities.Artist
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class SearchFilters(
    val district: String = "",
    val artForm: String = "",
    val minGroupSize: Int = 0,
    val maxBudget: Int = 0,
    val keyword: String = ""
)

class ArtistViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = (application as KalavidaraApp).artistRepository

    private val _searchFilters = MutableStateFlow(SearchFilters())
    val searchFilters: StateFlow<SearchFilters> = _searchFilters.asStateFlow()

    val allArtists: StateFlow<List<Artist>> = repository.getAllArtists()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    @OptIn(ExperimentalCoroutinesApi::class)
    val filteredArtists: StateFlow<List<Artist>> = _searchFilters.flatMapLatest { filters ->
        if (filters.keyword.isNotBlank()) {
            repository.searchByKeyword(filters.keyword)
        } else {
            repository.searchArtists(
                district = filters.district,
                artForm = filters.artForm,
                minGroupSize = filters.minGroupSize,
                maxBudget = filters.maxBudget
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val districts: StateFlow<List<String>> = repository.getDistricts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val artForms: StateFlow<List<String>> = repository.getArtForms()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedArtist = MutableStateFlow<Artist?>(null)
    val selectedArtist: StateFlow<Artist?> = _selectedArtist.asStateFlow()

    fun loadArtist(id: Long) {
        viewModelScope.launch {
            repository.getArtistById(id).collect { artist ->
                _selectedArtist.value = artist
            }
        }
    }

    fun updateFilters(filters: SearchFilters) {
        _searchFilters.value = filters
    }

    fun clearFilters() {
        _searchFilters.value = SearchFilters()
    }

    fun insertArtist(artist: Artist, onSuccess: (Long) -> Unit = {}) {
        viewModelScope.launch {
            val id = repository.insertArtist(artist)
            onSuccess(id)
        }
    }

    fun updateArtist(artist: Artist) {
        viewModelScope.launch {
            repository.updateArtist(artist)
        }
    }

    fun deleteArtist(artist: Artist) {
        viewModelScope.launch {
            repository.deleteArtist(artist)
        }
    }
}
