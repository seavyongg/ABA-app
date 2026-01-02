package com.example.speediz.ui.navigation


sealed class Route(val route: String) {
    data object OnBoarding : Route("on_boarding")
    data object Home : Route("home")
    data object Explore : Route("explore"){
        fun createRoute(category: String): String {
            return "explore?category=$category"
        }
    }
    data object Favorites : Route("favorites")

    data object Category : Route("category")

    data object MealDetail : Route("meal_detail/{mealId}") {
        fun createRoute(mealId: String) = "meal_detail/$mealId"
    }
}