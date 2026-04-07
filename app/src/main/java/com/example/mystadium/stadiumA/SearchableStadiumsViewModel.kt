package com.example.mystadium.stadiumA

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mystadium.database.ISearchableStadiumsRepository
import com.example.mystadium.database.SearchableStadium
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchableStadiumsViewModel @Inject constructor(private val repository: ISearchableStadiumsRepository) : ViewModel() {

    private val _stadiums = MutableStateFlow<List<SearchableStadium>>(emptyList())
    val stadiums: StateFlow<List<SearchableStadium>> = _stadiums.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _showOnlyLiked = MutableStateFlow(false)
    val showOnlyLiked: StateFlow<Boolean> = _showOnlyLiked

    private val allStadiums = repository.getAll() // Flow<List<SearchableStadium>>

    val filteredStadiums: StateFlow<List<SearchableStadium>> = combine(
        allStadiums,
        _searchQuery,
        _showOnlyLiked
    ) { stadiums, query, onlyLiked ->
        stadiums
            .filter { it.stadiumName.contains(query, ignoreCase = true) }
            .filter { if (onlyLiked) it.liked else true }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun toggleLike(stadium: SearchableStadium) {
        viewModelScope.launch {
            repository.update(stadium.copy(liked = !stadium.liked))
        }
    }

    fun toggleShowOnlyLiked() {
        _showOnlyLiked.value = !_showOnlyLiked.value
    }

    val likedStadiums: StateFlow<List<SearchableStadium>> =
        allStadiums
            .map { list -> list.filter { it.liked } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}