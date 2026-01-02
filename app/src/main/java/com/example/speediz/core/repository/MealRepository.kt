package com.example.speediz.core.repository

import com.example.speediz.core.data.MealsResponse

interface MealRepository{
    suspend fun getMeal(): List<MealsResponse>
}