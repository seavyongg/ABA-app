package com.example.speediz.ui.feature.home

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.speediz.core.data.CategoriesResponse
import com.example.speediz.core.data.MealsResponse
import com.example.speediz.core.database.toEntity
import com.example.speediz.ui.feature.favorite.FavoriteViewModel
import com.example.speediz.ui.navigation.Route
import com.example.speediz.ui.theme.fonSize

@Composable
fun ScreenHome(
    navigateTo: (String) -> Unit,
    onBack: () -> Unit
) {
    val viewModel = hiltViewModel<HomeVM>()
    val favoriteViewModel = hiltViewModel<FavoriteViewModel>()
    val favoriteIds by favoriteViewModel.favorites.collectAsState(initial = emptyList())
    val categories = viewModel.categoryList.collectAsState(initial = emptyList())

    val popularMeal = viewModel.popularMealList.collectAsState( initial = emptyList()).value
    val randomMeal = viewModel.mealList.collectAsState( initial = emptyList()).value
    val areaList = viewModel.areaList.collectAsState( initial = emptyList()).value

    val isLoading by viewModel.isLoading.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.getCategories()
        viewModel.getPopularMeals()
        viewModel.getMeals()
    }
   if (!isLoading){
       Scaffold(
           modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
           containerColor = Color.Transparent,
           contentColor = MaterialTheme.colorScheme.primary,
       ) {
           Column(
               modifier = Modifier
                   .fillMaxSize()
                   .padding(it)
                   .verticalScroll(rememberScrollState())
           ) {
               Text(text = "Good Morning", fontSize = 16.sp, color = Color.Gray)
               Text(
                   text = "Alena Sabyan" ,
                   fontSize = 28.sp ,
                   fontWeight = FontWeight.Bold ,
                   modifier = Modifier.padding(vertical = 8.dp)
               )

               Spacer(modifier = Modifier.height(16.dp))

               Row( modifier = Modifier.fillMaxWidth()) {
                   Text(
                       text = "Popular Recipes",
                       fontSize = 20.sp,
                       fontWeight = FontWeight.SemiBold,
                   )
               }

               LazyRow(modifier = Modifier.fillMaxWidth()) {
                   items(popularMeal) { meal ->
                       PopularMealCard(
                           meal = meal,
                           onClick = {
                               navigateTo(Route.MealDetail.createRoute(meal.id))
                           })
                   }
               }

               Spacer(modifier = Modifier.height(16.dp))
               Text(
                   text = "Categories",
                   modifier = Modifier.fillMaxWidth(),
                   fontSize = 20.sp,
                   fontWeight = FontWeight.SemiBold,
               )
               // Categories
               Row(
                   modifier = Modifier.fillMaxWidth().horizontalScroll( rememberScrollState()),
                   horizontalArrangement = Arrangement.spacedBy(8.dp)
               ) {
                   categories.value.forEach {
                           category ->
                       CategoryCard(category) {
                           navigateTo(Route.Explore.createRoute(category.category))
                       }
                   }
               }
               Spacer(modifier = Modifier.height(16.dp))
               Text(
                   text = "Areas",
                   modifier = Modifier.fillMaxWidth(),
                   fontSize = 20.sp,
                   fontWeight = FontWeight.SemiBold,
               )
               // Categories
               Row(
                   modifier = Modifier.fillMaxWidth().horizontalScroll( rememberScrollState()),
                   horizontalArrangement = Arrangement.spacedBy(8.dp)
               ) {
                   areaList.forEach {
                           area ->
                       AreaCard(area)
                   }
               }
               Spacer(modifier = Modifier.height(16.dp))
               // Popular Recipes
               Text(
                   text = "Random Meals",
                   fontSize = 20.sp,
                   fontWeight = FontWeight.SemiBold
               )

               Column(modifier = Modifier.fillMaxWidth()) {
                   randomMeal.take(4).chunked(2).forEach { meal ->
                       Row(
                           modifier = Modifier.fillMaxWidth(),
                           horizontalArrangement = Arrangement.spacedBy(8.dp)
                       ) {
                           meal.forEach { meal ->
                               val isFavorite = favoriteIds.any { it.id == meal.id }
                               RandomMealCard(
                                   meal = meal,
                                   isFavorite = isFavorite,
                                   onClick = {
                                       navigateTo(Route.MealDetail.createRoute(meal.id))
                                   },
                                   onFavoriteClick = {
                                       val entity = meal.toEntity()
                                       if ( isFavorite ) {
                                           favoriteViewModel.removeFavorite(entity)
                                       } else {
                                           favoriteViewModel.addFavorite(entity)
                                       }
                                   },
                                   modifier = Modifier.weight(1f) // make cards equal width
                               )
                           }

                           // If row has only 1 item, fill remaining space
                           if (meal.size == 1) {
                               Spacer(modifier = Modifier.weight(1f))
                           }
                       }
                       Spacer(modifier = Modifier.height(8.dp))
                   }
               }
           }
       }
   }else{
         Box(
              modifier = Modifier.fillMaxSize(),
              contentAlignment = Alignment.Center
         ) {
              androidx.compose.material3.CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary
              )
         }
   }
}
@Composable
fun AreaCard(
    area: String
) {
    Box(
        modifier = Modifier
            .padding(8.dp)
            .width(140.dp)
            .height(100.dp)
            .clip(RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        // Add a subtle gradient background to make it feel more alive
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                            MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)
                        )
                    )
                )
        )

        // Area text
        Text(
            text = area,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            ),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(12.dp)
        )
    }
}

@Composable
fun CategoryCard(
    category: CategoriesResponse,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(8.dp)
            .width(150.dp)
            .height(180.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable { onClick() }
    ) {
        // Category image
        Image(
            painter = rememberAsyncImagePainter(category.categoryThumb),
            contentDescription = category.category,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gradient overlay for better text visibility
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.6f)
                        )
                    )
                )
                .padding(12.dp)
        ) {
            Column {
                Text(
                    text = category.category,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = category.categoryDescription.take(40) + "...",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = MaterialTheme.colorScheme.primary.copy(0.8f)
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}



@Composable
fun RandomMealCard(
    meal: MealsResponse,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier : Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary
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
                        .clickable { onClick() }
                )
                IconButton(
                    onClick = { onFavoriteClick() },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                        .size(24.dp)
                        .clickable{
                            onFavoriteClick()
                        }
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
                    if (meal.meal.length > 20) meal.meal.take(10) + "..." else meal.meal
                    , fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text(
                    "${meal.category} • ${meal.area}"
                    , fontSize = 12.sp, maxLines = 1
                )
            }
        }
    }
}

@Composable
fun PopularMealCard(meal: MealsResponse, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .width(180.dp)
            .padding(end = 16.dp)
            .clickable { onClick() },
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary
        )
    ) {
        Column {
            Image(
                painter = rememberAsyncImagePainter(meal.mealThumb),
                contentDescription = meal.meal,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth()
            )
            Column(modifier = Modifier.padding(8.dp)) {
                Text( if (meal.meal.length > 20) meal.meal.take(17) + "..." else meal.meal
                    , fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text("${meal.category} • ${meal.area}", fontSize = 12.sp)
            }
        }
    }
}