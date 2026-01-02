package com.example.speediz.ui.feature.favorite

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.example.speediz.ui.navigation.Route

fun NavGraphBuilder.screenFavorite(
    navigateTo: (String) -> Unit,
) {
   composable(Route.Favorites.route){
         ScreenFavorite(
              navigateTo = navigateTo,
         )
   }
}

fun NavController.navigateToFavorite(
    navOptions : NavOptions ? = null
) {
    this.navigate(Route.Favorites.route, navOptions)
}