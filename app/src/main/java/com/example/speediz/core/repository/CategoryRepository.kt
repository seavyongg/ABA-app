package com.example.speediz.core.repository

import com.example.speediz.core.data.CategoriesResponse

interface CategoryRepository {
    suspend fun getCategories(): List<CategoriesResponse>
}