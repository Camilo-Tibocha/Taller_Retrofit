package com.example.taller_recetas_retrofit.data

data class MealResponse(
    val meals: List<Meal>
)

data class Meal(

    val strMeal: String,
    val strMealThumb: String,
    val strInstructions: String,
    val strYoutube: String?,

    val strIngredient1: String?,
    val strIngredient2: String?,
    val strIngredient3: String?,
    val strIngredient4: String?,
    val strIngredient5: String?
)