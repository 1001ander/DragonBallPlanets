package edu.ucne.dragonballplanets.presentation.planets.list

sealed interface PlanetListEvent {
    data class UpdateFilters(val name: String) : PlanetListEvent
    data object Search : PlanetListEvent
}