package com.example.speediz.core.repository

import com.example.speediz.core.data.CategoriesResponse
import com.example.speediz.core.network.SafeApiRequest
import com.example.speediz.core.network.services.ApiService
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val api : ApiService
): SafeApiRequest(), CategoryRepository {
    override suspend fun getCategories() : List<CategoriesResponse> {
        return apiRequest { api.getCategories() }
    }
}