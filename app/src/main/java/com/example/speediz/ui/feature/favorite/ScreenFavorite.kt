package com.example.speediz.ui.feature.favorite

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.speediz.core.database.MealsEntity
import com.example.speediz.ui.navigation.Route

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenFavorite(
    navigateTo: (String) -> Unit,
) {
    val favoriteViewModel = hiltViewModel<FavoriteViewModel>()
    val favoriteList by favoriteViewModel.favorites.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Favorite Food") },
            )
        },
        modifier = Modifier.fillMaxSize().statusBarsPadding()
    ) { padding ->
       if (!favoriteViewModel.isLoading.collectAsState().value) {
           Column(
               modifier = Modifier
                   .fillMaxSize()
                   .padding(padding)
           ) {
               // --- Meals Grid ---
               if (favoriteList.isEmpty()) {
                   Box(
                       modifier = Modifier.fillMaxSize() ,
                       contentAlignment = Alignment.Center
                   ) {
                       Text("No meals found" , color = Color.Gray)
                   }
               } else {
                   androidx.compose.foundation.lazy.grid.LazyVerticalGrid(
                       columns = androidx.compose.foundation.lazy.grid.GridCells.Fixed(2) ,
                       modifier = Modifier.fillMaxSize() ,
                       contentPadding = androidx.compose.foundation.layout.PaddingValues(8.dp)
                   ) {
                       items(favoriteList.size) { index ->
                           val meal = favoriteList[index]
                           val isFavorite = favoriteList.any { it.id == meal.id }
                           MealCard(
                               meal = meal ,
                               isFavorite = isFavorite ,
                               onClick = { navigateTo(Route.MealDetail.createRoute(meal.id)) } ,
                               onFavoriteClick = {
                                   favoriteViewModel.removeFavorite(meal)
                               } ,
                               modifier = Modifier.padding(4.dp)
                           )
                       }
                   }
               }
           }
       } else {
              Box(
                modifier = Modifier.fillMaxSize() ,
                contentAlignment = Alignment.Center
              ) {
                  CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.primary
                  )
              }
       }
    }
}

@Composable
fun MealCard(
    meal: MealsEntity,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier : Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column {
            Box {
                Image(
                    painter = rememberAsyncImagePainter(meal.mealThumb),
                    contentDescription = meal.meal,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .height(120.dp)
                        .fillMaxWidth()
                )
                IconButton(
                    onClick = { onFavoriteClick() },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(24.dp)
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder ,
                        contentDescription = "Favorite" ,
                        tint = if (isFavorite) Color.Red else Color.White
                    )
                }
            }
            Column(modifier = Modifier.padding(8.dp)) {
                Text(
                    if (meal.meal.length > 10) meal.meal.take(17) + "..." else meal.meal
                    , fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text("${meal.category} • ${meal.area}", fontSize = 12.sp,maxLines = 1)
            }
        }
    }
}
