package edu.ucne.dragonballplanets.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.ucne.dragonballplanets.presentation.planets.detail.PlanetDetailScreen
import edu.ucne.dragonballplanets.presentation.planets.list.PlanetListScreen

@Composable
fun PlanetNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.List
    ) {
        composable<Screen.List> {
            PlanetListScreen(
                onPlanetClick = { planetId ->
                    navController.navigate(Screen.Detail(id = planetId))
                }
            )
        }

        composable<Screen.Detail> {
            PlanetDetailScreen(
                onBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}

