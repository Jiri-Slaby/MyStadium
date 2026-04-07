package com.example.mystadium.stadiumA

import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mystadium.database.Stadium
import com.example.mystadium.database.StadiumsLocalRepositoryImpl
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@HiltViewModel
class StadiumListViewModel @Inject constructor(
    private val repository: StadiumsLocalRepositoryImpl
) : ViewModel() {

    private val _stadiums = MutableStateFlow<List<Stadium>>(emptyList())
    val stadiums: StateFlow<List<Stadium>> = _stadiums.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAll()
                .collect { _stadiums.value = it }
        }
    }

    fun getStadiumById(id: Long): Flow<Stadium?> {
        return repository.getStadiumById(id)
    }

    fun deleteStadium(stadium: Stadium) {
        viewModelScope.launch {
            repository.delete(stadium)
        }
    }

}