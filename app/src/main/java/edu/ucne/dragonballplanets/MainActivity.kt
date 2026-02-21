package edu.ucne.dragonballplanets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import edu.ucne.dragonballplanets.presentation.navigation.PlanetNavHost
import edu.ucne.dragonballplanets.ui.theme.DragonBallPlanetsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DragonBallPlanetsTheme {
                PlanetNavHost()
            }
        }
    }
}