package com.example.taller_recetas_retrofit

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.taller_recetas_retrofit.data.Meal
import com.example.taller_recetas_retrofit.viewmodel.MealViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            val viewModel: MealViewModel = viewModel()

            val meal by viewModel.meal

            RecipeScreen(
                meal = meal,
                onLoadMeal = {
                    viewModel.loadMeal()
                },
                onYoutubeClick = { url ->

                    val intent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(url)
                    )

                    startActivity(intent)
                }
            )
        }
    }
}

@Composable
fun RecipeScreen(
    meal: Meal?,
    onLoadMeal: () -> Unit,
    onYoutubeClick: (String) -> Unit
) {

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(
                    rememberScrollState()
                ),

            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Button(
                onClick = {
                    onLoadMeal()
                }
            ) {

                Text("Cargar receta")
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            meal?.let {

                Text(
                    text = it.strMeal,
                    style =
                        MaterialTheme.typography.headlineSmall
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                AsyncImage(
                    model = it.strMealThumb,
                    contentDescription =
                        "Imagen receta",

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Text(
                    text = "Ingredientes",
                    style =
                        MaterialTheme.typography.titleMedium
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text("• ${it.strIngredient1}")
                Text("• ${it.strIngredient2}")
                Text("• ${it.strIngredient3}")
                Text("• ${it.strIngredient4}")
                Text("• ${it.strIngredient5}")

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Text(
                    text = "Preparación",
                    style =
                        MaterialTheme.typography.titleMedium
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(it.strInstructions)

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                if (!it.strYoutube.isNullOrEmpty()) {

                    Button(
                        onClick = {
                            onYoutubeClick(it.strYoutube)
                        }
                    ) {

                        Text("Ver video")
                    }
                }
            }
        }
    }
}