package com.example.pokedex_kmp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pokedex_kmp.navigation.HomeRoute
import com.example.pokedex_kmp.navigation.PokedexRoute
import com.example.pokedexkmp.ui.HomeScreen
import org.jetbrains.compose.resources.painterResource

import pokedex_kmp.composeapp.generated.resources.Res
import pokedex_kmp.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        val navController = rememberNavController()

        NavHost( navController = navController,
            startDestination = HomeRoute
        ) {

            composable<HomeRoute> {
                HomeScreen(
                    onSeePokedexClick = {
                        navController.navigate(PokedexRoute)
                    }
                )
            }

        }
    }
}
