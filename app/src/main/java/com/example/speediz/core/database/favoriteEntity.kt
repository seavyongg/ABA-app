package com.example.speediz.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.example.speediz.core.data.MealsResponse
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Entity(tableName = "favorite_meals")
data class MealsEntity(
    @PrimaryKey
    val id : String,
    val meal : String,
    val drinkAlternate: String?,
    val category: String,
    val area: String,
    val instructions: String,
    val mealThumb: String,
    val tags: String?,
    val youtube: String,
    val source: String?,
    val categoryId: String,
    val ingredients: List<Ingredient>,
){
    data class Ingredient(
        val ingredient: String,
        val measure: String
    )
}

class IngredientConverter {

    @TypeConverter
    fun fromIngredientList(value: List<MealsEntity.Ingredient>): String {
        return Gson().toJson(value)
    }

    @TypeConverter
    fun toIngredientList(value: String): List<MealsEntity.Ingredient> {
        val listType = object : TypeToken<List<MealsEntity.Ingredient>>() {}.type
        return Gson().fromJson(value, listType)
    }
}
fun MealsResponse.toEntity(): MealsEntity {
    return MealsEntity(
        id = id,
        meal = meal,
        drinkAlternate = drinkAlternate,
        category = category,
        area = area,
        instructions = instructions,
        mealThumb = mealThumb,
        tags = tags,
        youtube = youtube,
        source = source,
        categoryId = categoryId,
        ingredients = ingredients.map {
            MealsEntity.Ingredient(
                ingredient = it.ingredient,
                measure = it.measure
            )
        }
    )
}
