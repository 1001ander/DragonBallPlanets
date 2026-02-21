package edu.ucne.dragonballplanets.presentation.planets.list

sealed interface PlanetListEvent {
    data class UpdateNameFilter(val name: String) : PlanetListEvent
    data object Search : PlanetListEvent
    data object LoadPlanets : PlanetListEvent
}