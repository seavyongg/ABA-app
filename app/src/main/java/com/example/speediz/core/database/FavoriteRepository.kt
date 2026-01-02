package com.example.speediz.core.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FavoriteRepository @Inject constructor(
    private val dao: FavoriteDao
) {
    fun getAllFavorites(): Flow<List<MealsEntity>> = dao.getAllFavoriteMeals()

    suspend fun addFavorite(meal: MealsEntity) = dao.insertFavoriteMeal( meal)

    suspend fun removeFavorite(meal: MealsEntity) = dao.deleteFavoriteMeal( meal.id)

    fun isFavorite(mealId: String): Flow<Boolean> = dao.isFavoriteMeal( mealId)
}