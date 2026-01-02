package com.example.speediz.ui.feature.explore

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.speediz.ui.navigation.Route

fun NavGraphBuilder.screenExplore(
    navigateTo: (String) -> Unit,
    onBack: () -> Unit
) {
    composable(
        route = "explore?category={category}",
        arguments = listOf(
            androidx.navigation.navArgument("category") {
                type = androidx.navigation.NavType.StringType
                defaultValue = ""
                nullable = true
            }
        )
    ) { backStackEntry ->
        val categoryArg = backStackEntry.arguments?.getString("category")
        ScreenExplore(
            navigateTo = navigateTo,
            selectedCategoryArg = categoryArg
        )
    }
}

fun NavController.navigateToExplore(
    navOptions : NavOptions? = null
) {
    this.navigate(Route.Explore.route, navOptions)
}