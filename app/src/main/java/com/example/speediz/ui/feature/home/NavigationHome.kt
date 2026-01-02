package com.example.speediz.ui.feature.home

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.speediz.ui.navigation.Route

fun NavGraphBuilder.screenHome(
    navigateTo: (String) -> Unit,
    onBack: () -> Unit
) {
    composable(Route.Home.route){
        ScreenHome(
            navigateTo = navigateTo,
            onBack = onBack
        )
    }
}
fun NavController.navigateToHome(
    navOptions: androidx.navigation.NavOptions ? = null
) {
    this.navigate(Route.Home.route, navOptions)
}