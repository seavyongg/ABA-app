package com.example.speediz.ui.graphs

import android.view.WindowInsets
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContent
import androidx.compose.foundation.layout.statusBarsIgnoringVisibility
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.WindowInsetsAnimation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import com.example.speediz.ui.feature.explore.navigateToExplore
import com.example.speediz.ui.feature.favorite.navigateToFavorite
import com.example.speediz.ui.feature.home.navigateToHome
import com.example.speediz.ui.feature.meal.navigateToMealDetail
import com.example.speediz.ui.navigation.Route
import com.example.speediz.ui.navigation.navigate

@OptIn(ExperimentalSharedTransitionApi::class, ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val startDestination = Route.OnBoarding.route
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    Scaffold(
        bottomBar = {
            if (currentRoute != Route.OnBoarding.route) {
                NavigateToAppGraph(
                    navController = navController
                )
            }
        },
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(0.dp)
            )
        },
        containerColor = Color.Transparent

    ) { innerPadding ->
        SharedTransitionLayout {
            CompositionLocalProvider(
                LocalSharedTransitionScope provides this@SharedTransitionLayout,
            )
            {
                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                    modifier = modifier.padding(innerPadding),
                ) {
                    navigate(
                        navController = navController
                    )

                }
            }
        }
    }
}
@OptIn(ExperimentalSharedTransitionApi::class)
val LocalSharedTransitionScope = compositionLocalOf<SharedTransitionScope?> { null }

@Composable
fun NavigateToAppGraph(
    navController: NavHostController
) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val routes = listOf(
        Route.Home,
        Route.Explore,
        Route.Favorites
    )
    NavigationBar(
        contentColor = MaterialTheme.colorScheme.primary,
        modifier = Modifier.background( MaterialTheme.colorScheme.secondary)
    ) {
        routes.forEach { screenRoute ->
            val bottomBarRoute = getBottomBarRoute(currentRoute)

            NavigationBarItem(
                selected = bottomBarRoute == screenRoute.route,
                onClick = {
                    when (screenRoute) {
                        Route.Home -> navController.navigateToHome()
                        Route.Explore -> navController.navigateToExplore()
                        Route.Favorites -> navController.navigateToFavorite()
                        else -> {}
                    }
                },
                label = { Text(screenRoute.route) },
                icon = {
                    when (screenRoute) {
                        Route.Home -> Icon(Icons.Default.Home, contentDescription = Route.Home.route)
                        Route.Explore -> Icon(Icons.Default.Search, contentDescription = Route.Explore.route)
                        Route.Favorites -> Icon(Icons.Default.Favorite, contentDescription = Route.Favorites.route)
                        else -> {}
                    }
                }
            )
        }
    }
}

fun getBottomBarRoute(currentRoute: String?): String? {
    return when {
        currentRoute == null -> null
        currentRoute.startsWith(Route.Home.route) -> Route.Home.route
        currentRoute.startsWith(Route.Explore.route) || currentRoute.startsWith(Route.MealDetail.createRoute(mealId = "")) -> Route.Explore.route
        currentRoute.startsWith(Route.Favorites.route) -> Route.Favorites.route
        else -> null
    }
}