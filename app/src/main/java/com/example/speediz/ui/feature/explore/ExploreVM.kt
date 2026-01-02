package com.example.speediz.ui.feature.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.speediz.core.data.CategoriesResponse
import com.example.speediz.core.data.MealsResponse
import com.example.speediz.core.repository.CategoryRepository
import com.example.speediz.core.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExploreVM @Inject constructor(
    private val mealRepository: MealRepository,
    private val categoryRepository : CategoryRepository
): ViewModel() {
    private val _allMeals = MutableStateFlow<List<MealsResponse>>(emptyList())
    private val _mealList = MutableStateFlow<List<MealsResponse>>(emptyList())
    val mealList: StateFlow<List<MealsResponse>> = _mealList

    private val _categoryList = MutableStateFlow<List<CategoriesResponse>>(emptyList())
    val categoryList: StateFlow<List<CategoriesResponse>> = _categoryList

    private val _selectedCategory = MutableStateFlow("0")
    val selectedCategory: StateFlow<String> = _selectedCategory

    private val _favorites = MutableStateFlow<Set<String>>(emptySet())
    val favorites: Set<String> get() = _favorites.value

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading

    fun selectCategory(categoryId: String) {
        _selectedCategory.value = categoryId
    }

    fun toggleFavorite(mealId: String) {
        _favorites.value = if (_favorites.value.contains(mealId)) {
            _favorites.value - mealId
        } else {
            _favorites.value + mealId
        }
    }
    init {
        isLoading.value = true
        // Assume we load everything once (locally or from repository)
        viewModelScope.launch {
            _allMeals.value = mealRepository.getMeal()   // load full list
            _categoryList.value = categoryRepository.getCategories()
            _mealList.value = _allMeals.value                  // show all initially
        }
        isLoading.value = false
    }
    fun fetchMealsByCategory(categoryId: String) {
        val category = if (categoryId == "0") null else categoryId
        isLoading.value = true
        _mealList.value = if (category.isNullOrEmpty()) {
            _allMeals.value
        } else {
            _allMeals.value.filter { it.category.equals(category, ignoreCase = true) }
        }
        isLoading.value = false
    }
}