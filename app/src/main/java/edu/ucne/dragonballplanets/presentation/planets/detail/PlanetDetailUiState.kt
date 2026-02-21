package edu.ucne.dragonballplanets.presentation.planets.detail

import edu.ucne.dragonballplanets.domain.model.Planet

data class PlanetDetailUiState(
    val isLoading: Boolean = false,
    val planet: Planet? = null,
    val error: String? = null
)