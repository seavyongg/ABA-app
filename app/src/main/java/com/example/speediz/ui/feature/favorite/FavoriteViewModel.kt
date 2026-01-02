package com.example.speediz.ui.feature.favorite

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.speediz.core.database.FavoriteRepository
import com.example.speediz.core.database.MealsEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoriteViewModel @Inject constructor(
    private val repository : FavoriteRepository
): ViewModel() {
    val favorites = repository.getAllFavorites()
        .stateIn(viewModelScope , SharingStarted.WhileSubscribed(5000), emptyList())

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading
    fun addFavorite(meal: MealsEntity) {
        isLoading.value = true
        viewModelScope.launch {
            repository.addFavorite(meal)
        }
        isLoading.value = false
    }

    fun removeFavorite(meal: MealsEntity) {
        isLoading.value = true
        viewModelScope.launch {
            repository.removeFavorite(meal)
        }
        isLoading.value = false
    }
}