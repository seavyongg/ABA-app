package com.example.speediz.ui.feature.explore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import coil.compose.rememberAsyncImagePainter
import com.example.speediz.core.data.MealsResponse
import com.example.speediz.core.database.toEntity
import com.example.speediz.ui.feature.favorite.FavoriteViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScreenExplore(
    navigateTo: (String) -> Unit,
    selectedCategoryArg: String? = null
) {
    val viewModel = hiltViewModel<ExploreVM>()
    val favoriteViewModel = hiltViewModel<FavoriteViewModel>()
    val favoriteIds by favoriteViewModel.favorites.collectAsState(initial = emptyList())
    val mealList = viewModel.mealList.collectAsState()
    val categoryList = viewModel.categoryList.collectAsState()
    val selectedCategory = viewModel.selectedCategory.collectAsState()

    LaunchedEffect(selectedCategoryArg) {
        if (!selectedCategoryArg.isNullOrEmpty() && selectedCategory.value != selectedCategoryArg) {
            viewModel.selectCategory(selectedCategoryArg)
        }
    }

    // Fetch meals whenever selectedCategory changes
    LaunchedEffect(selectedCategory.value) {
        viewModel.fetchMealsByCategory(selectedCategory.value)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Explore Food") },
            )
        },
        modifier = Modifier.fillMaxSize().statusBarsPadding()
    ) { padding ->
        if (viewModel.isLoading.collectAsState().value) {
            Box(
                modifier = Modifier.fillMaxSize() ,
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
        else{
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                // --- Category Chips Section ---
                androidx.compose.foundation.lazy.LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp , vertical = 12.dp)
                ) {
                    items(categoryList.value) { category ->
                        // Check if this category is selected
                        val isSelected = selectedCategory.value == category.category

                        CategoryChip(
                            text = category.category ,
                            isSelected = isSelected ,
                            onClick = {
                                // If already selected, reset to "All"
                                viewModel.selectCategory(
                                    if (isSelected) "0" else category.category
                                )
                            }
                        )
                    }
                }

                // --- Meals Grid ---
                if (mealList.value.isEmpty()) {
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
                        items(mealList.value.size) { index ->
                            val meal = mealList.value[index]
                            val isFavorite = favoriteIds.any { it.id == meal.id }
                            MealCard(
                                meal = meal ,
                                isFavorite = isFavorite ,
                                onClick = { navigateTo(meal.id) } ,
                                onFavoriteClick = {
                                    val entity = meal.toEntity()
                                    if (isFavorite) {
                                        favoriteViewModel.removeFavorite(entity)
                                    } else {
                                        favoriteViewModel.addFavorite(entity)
                                    }
                                } ,
                                modifier = Modifier.padding(4.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
@Composable
fun CategoryChip(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .clickable { onClick() }
            .background(
                color = if (isSelected)
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                else
                    MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(50)
            )
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = text,
            color = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.onSurface,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun MealCard(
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
            .padding(8.dp)
            .clickable { onClick() },
        colors = androidx.compose.material3.CardDefaults.cardColors(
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
                Text("${meal.category} • ${meal.area}", fontSize = 12.sp, maxLines = 1)
            }
        }
    }
}
