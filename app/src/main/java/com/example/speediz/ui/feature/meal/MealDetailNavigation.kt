package com.example.speediz.ui.feature.meal

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.speediz.ui.feature.explore.ExploreVM
import com.example.speediz.ui.navigation.Route

fun NavGraphBuilder.screenMealDetail(
    onBack: () -> Unit,
) {
        composable(
            route = Route.MealDetail.route,
            arguments = listOf(navArgument("mealId") { type = NavType.StringType })
        ) { backStackEntry ->
            val mealId = backStackEntry.arguments?.getString("mealId") ?: return@composable
            val viewModel : ExploreVM = hiltViewModel() // Just call hiltViewModel() without args

            val mealList by viewModel.mealList.collectAsState()
            val favorites by remember { derivedStateOf { viewModel.favorites } }

            val meal = mealList.find { it.id == mealId }

            if (meal != null) {
                MealDetailScreen(
                    meal = meal ,
                    isFavorite = favorites.contains(meal.id) ,
                    onBack = onBack ,
                    onFavoriteClick = { viewModel.toggleFavorite(meal.id) }
                )
            }
        }

}

fun NavController.navigateToMealDetail(
    mealId: String,
    navOptions: androidx.navigation.NavOptions? = null
) {
    this.navigate(Route.MealDetail.createRoute(mealId), navOptions)
}


