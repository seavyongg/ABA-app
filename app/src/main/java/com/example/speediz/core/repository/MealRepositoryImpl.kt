package com.example.speediz.core.repository

import com.example.speediz.core.data.MealsResponse
import com.example.speediz.core.network.SafeApiRequest
import com.example.speediz.core.network.services.ApiService
import javax.inject.Inject

class MealRepositoryImpl @Inject constructor(
    private val api: ApiService
): SafeApiRequest(), MealRepository {
    override suspend fun getMeal() : List<MealsResponse> {
        return apiRequest {
            api.getMeals()
        }
    }
}