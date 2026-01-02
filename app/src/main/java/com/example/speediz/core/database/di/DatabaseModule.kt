package com.example.speediz.core.database.di

import android.content.Context
import androidx.room.Room
import com.example.speediz.core.database.FavoriteDao
import com.example.speediz.core.database.FavoriteDatabase
import com.example.speediz.core.database.FavoriteRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FavoriteDatabase {
        return Room.databaseBuilder(
            context,
            FavoriteDatabase::class.java,
            "favorite_meal_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideFavoriteMealDao(db: FavoriteDatabase): FavoriteDao {
        return db.favoriteDao()
    }

    @Provides
    @Singleton
    fun provideFavoriteRepository(dao: FavoriteDao): FavoriteRepository {
        return FavoriteRepository(dao)
    }
}