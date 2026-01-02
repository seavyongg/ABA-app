package com.example.speediz.core.repository.di

import com.example.speediz.core.repository.CategoryRepository
import com.example.speediz.core.repository.CategoryRepositoryImpl
import com.example.speediz.core.repository.MealRepository
import com.example.speediz.core.repository.MealRepositoryImpl
import com.example.speediz.core.repository.SignInRepository
import com.example.speediz.core.repository.SignInRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindSignInRepository(
        impl: SignInRepositoryImpl
    ): SignInRepository

    @Binds
    @Singleton
    abstract fun bindCategoryRepository(
        impl: CategoryRepositoryImpl
    ): CategoryRepository

    @Binds
    @Singleton
    abstract fun bindMealRepository(
        impl: MealRepositoryImpl
    ): MealRepository

}
