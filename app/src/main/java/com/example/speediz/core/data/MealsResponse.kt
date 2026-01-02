package com.example.speediz.core.data

data class MealsResponse(
    val id : String,
    val meal : String,
    val drinkAlternate: String?,
    val category: String,
    val area: String,
    val instructions: String,
    val mealThumb: String,
    val tags: String?,
    val youtube: String,
    val source: String?,
    val categoryId: String,
    val ingredients: List<Ingredient>,
){
    data class Ingredient(
        val ingredient: String,
        val measure: String
    )
}
