package com.example.taller_recetas_retrofit.network

import com.example.taller_recetas_retrofit.data.MealResponse
import retrofit2.http.GET

interface MealApi {

    @GET("random.php")
    suspend fun getRandomMeal(): MealResponse
}