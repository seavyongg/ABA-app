package com.example.speediz.core.database

import androidx.room.Database
import androidx.room.TypeConverters


@Database(
    entities = [MealsEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(IngredientConverter::class)
abstract class FavoriteDatabase : androidx.room.RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
}