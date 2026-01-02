package com.example.speediz.core.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorite_meals")
    fun getAllFavoriteMeals(): Flow<List<MealsEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteMeal(meal: MealsEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_meals WHERE id = :mealId)")
    fun isFavoriteMeal(mealId: String): Flow<Boolean>

    @Query("DELETE FROM favorite_meals WHERE id = :mealId")
    suspend fun deleteFavoriteMeal(mealId: String)
}