package edu.ucne.dragonballplanets.presentation.planets.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import edu.ucne.dragonballplanets.domain.model.Planet
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PlanetListScreen(
    viewModel: PlanetListViewModel = hiltViewModel(),
    onPlanetClick: (Int) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    PlanetListBody(
        state = state,
        onEvent = viewModel::onEvent,
        onPlanetClick = onPlanetClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanetListBody(
    state: PlanetListUiState,
    onEvent: (PlanetListEvent) -> Unit,
    onPlanetClick: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Dragon Ball Planets") }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {


            OutlinedTextField(
                value = state.filterName,
                onValueChange = { onEvent(PlanetListEvent.UpdateNameFilter(it)) },
                label = { Text("Buscar planeta") },
                placeholder = { Text("Escribe el nombre...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                singleLine = true
            )

            if (state.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.error?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.planets) { planet ->
                    PlanetItem(
                        planet = planet,
                        onClick = { onPlanetClick(planet.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun PlanetItem(
    planet: Planet,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = planet.image,
                contentDescription = planet.name,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = planet.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = if (planet.isDestroyed) "Destruido" else "Activo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (planet.isDestroyed)
                        MaterialTheme.colorScheme.error
                    else
                        MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PlanetListScreenPreview() {
    PlanetListBody(
        state = PlanetListUiState(
            isLoading = false,
            planets = listOf(
                Planet(
                    id = 1,
                    name = "Earth",
                    isDestroyed = false,
                    description = "Planet where Goku was raised",
                    image = "https://dragonball-api.com/planetas/Tierra_Dragon_Ball.webp",
                    characters = emptyList()
                ),
                Planet(
                    id = 2,
                    name = "Namek",
                    isDestroyed = true,
                    description = "Home planet of Piccolo",
                    image = "https://dragonball-api.com/planetas/Namek_Dragon_Ball.webp",
                    characters = emptyList()
                )
            ),
            error = null,
            filterName = ""
        ),
        onEvent = {},
        onPlanetClick = {}
    )
}