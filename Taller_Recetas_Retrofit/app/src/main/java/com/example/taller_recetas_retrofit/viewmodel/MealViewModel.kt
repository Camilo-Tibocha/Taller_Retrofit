package com.example.taller_recetas_retrofit.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.taller_recetas_retrofit.data.Meal
import com.example.taller_recetas_retrofit.network.RetrofitInstance
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {

    private val _meal =
        mutableStateOf<Meal?>(null)

    val meal: State<Meal?> = _meal

    init {
        loadMeal()
    }

    fun loadMeal() {

        viewModelScope.launch {

            try {

                val response =
                    RetrofitInstance.api.getRandomMeal()

                _meal.value = response.meals.first()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}