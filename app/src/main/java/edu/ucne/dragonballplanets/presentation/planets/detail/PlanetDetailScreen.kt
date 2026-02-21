package edu.ucne.dragonballplanets.presentation.planets.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import edu.ucne.dragonballplanets.domain.model.Character
import edu.ucne.dragonballplanets.domain.model.Planet
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PlanetDetailScreen(
    viewModel: PlanetDetailViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    PlanetDetailBody(
        state = state,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanetDetailBody(
    state: PlanetDetailUiState,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Planeta") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->

        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        state.error?.let { error ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        state.planet?.let { planet ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    AsyncImage(
                        model = planet.image,
                        contentDescription = planet.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp),
                        contentScale = ContentScale.Crop
                    )
                }

                item {
                    Text(
                        text = planet.name,
                        style = MaterialTheme.typography.headlineMedium
                    )
                }

                item {
                    Text(
                        text = "Estado: ${if (planet.isDestroyed) "Destruido" else "Activo"}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (planet.isDestroyed)
                            MaterialTheme.colorScheme.error
                        else
                            MaterialTheme.colorScheme.primary
                    )
                }

                item {
                    Text(
                        text = planet.description,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                if (planet.characters.isNotEmpty()) {
                    item {
                        Text(
                            text = "Personajes de este planeta:",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    items(planet.characters) { character ->
                        CharacterItem(character = character)
                    }
                }
            }
        }
    }
}

@Composable
fun CharacterItem(character: Character) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                modifier = Modifier.size(50.dp)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = character.name,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PlanetDetailScreenPreview() {
    PlanetDetailBody(
        state = PlanetDetailUiState(
            isLoading = false,
            planet = Planet(
                id = 1,
                name = "Earth",
                isDestroyed = false,
                description = "Earth is the main setting of the Dragon Ball series. It is inhabited by Earthlings, anthropomorphic animals, and other alien races.",
                image = "https://dragonball-api.com/planetas/Tierra_Dragon_Ball.webp",
                characters = listOf(
                    Character(
                        id = 1,
                        name = "Goku",
                        image = "https://dragonball-api.com/characters/goku_normal.webp"
                    ),
                    Character(
                        id = 2,
                        name = "Krillin",
                        image = "https://dragonball-api.com/characters/Krillin.webp"
                    ),
                    Character(
                        id = 3,
                        name = "Yamcha",
                        image = "https://dragonball-api.com/characters/Yamcha.webp"
                    )
                )
            ),
            error = null
        ),
        onBack = {}
    )
}
