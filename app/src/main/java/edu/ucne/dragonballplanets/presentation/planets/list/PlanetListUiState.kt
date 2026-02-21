package edu.ucne.dragonballplanets.presentation.planets.list

import edu.ucne.dragonballplanets.domain.model.Planet

data class PlanetListUiState(
    val isLoading: Boolean = false,
    val planets: List<Planet> = emptyList(),
    val error: String? = null,
    val filterName: String = ""
)