package com.example.speediz.ui.feature.home

import android.util.Log
import androidx.compose.runtime.mutableStateOf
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
class HomeVM @Inject constructor(
    private val categoryRepository: CategoryRepository,
    private val mealRepository : MealRepository
) : ViewModel(){
    private val _categoryList = MutableStateFlow<List<CategoriesResponse>>(emptyList())
    val categoryList: StateFlow<List<CategoriesResponse>> = _categoryList

    private val _mealList = MutableStateFlow<List<MealsResponse>>(emptyList())
    val mealList: StateFlow<List<MealsResponse>> = _mealList

    private val _popularMealList = MutableStateFlow<List<MealsResponse>>(emptyList())
    val popularMealList: StateFlow<List<MealsResponse>> = _popularMealList

    private val _areaList = MutableStateFlow<List<String>>(emptyList())
    val areaList: StateFlow<List<String>> = _areaList

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading

    private val _isSuccess = MutableStateFlow<String?>(null)
    val isSuccess: StateFlow<String?> = _isSuccess

    init {
        getCategories()
    }

    fun getCategories() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = categoryRepository.getCategories()
                _categoryList.value = response
                if (response.isNotEmpty()) {
                    _isSuccess.value = "Success"
                } else {
                    _isSuccess.value = "No Categories Found"
                }
            } catch (e: Exception) {
                Log.d("HomeVM" , "getCategories: ${e.message}" )
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getMeals() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = mealRepository.getMeal()
                _mealList.value = response.shuffled()
                _areaList.value = response.map { it.area }.distinct()
                if (response.isNotEmpty()) {
                    _isSuccess.value = "Success"
                } else {
                    _isSuccess.value = "No Meals Found"
                }
            } catch (e: Exception) {
                Log.d("HomeVM" , "getMealsByCategory: ${e.message}" )
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun getPopularMeals() {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val response = mealRepository.getMeal()
                val filteredMeals = response.take(4).map { it }
                _popularMealList.value = filteredMeals
                if (response.isNotEmpty()) {
                    _isSuccess.value = "Success"
                } else {
                    _isSuccess.value = "No Popular Meals Found"
                }
            } catch (e: Exception) {
                Log.d("HomeVM" , "getPopularMeals: ${e.message}" )
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}