package com.example.speediz.ui.navigation


import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.speediz.OnBoardScreen
import com.example.speediz.ui.feature.explore.screenExplore
import com.example.speediz.ui.feature.favorite.screenFavorite
import com.example.speediz.ui.feature.home.navigateToHome
import com.example.speediz.ui.feature.home.screenHome
import com.example.speediz.ui.feature.meal.navigateToMealDetail
import com.example.speediz.ui.feature.meal.screenMealDetail

fun NavGraphBuilder.navigate(
    navController: NavController
) {
    composable(Route.OnBoarding.route) {
        OnBoardScreen(
            navigateTo = {
                navController.navigate(Route.Home.route){
                    popUpTo(Route.OnBoarding.route){
                        inclusive = true
                    }
                }
            }
        )
    }

    screenHome(
        navigateTo = { route ->
            navController.navigate(route) {
                popUpTo(Route.OnBoarding.route) {
                    inclusive = false
                }
            }
                     },
        onBack = { navController.popBackStack() }
    )

    screenMealDetail(
        onBack = { navController.popBackStack() }
    )

    screenExplore(
        navigateTo = { id ->
            navController.navigateToMealDetail(
                mealId = id
            ) },
        onBack = { navController.popBackStack() }
    )

    screenFavorite(
        navigateTo = { route ->
            navController.navigate(route)
                     }
    )
}