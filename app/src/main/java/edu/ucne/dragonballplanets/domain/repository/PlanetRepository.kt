package edu.ucne.dragonballplanets.domain.repository

import edu.ucne.dragonballplanets.domain.model.Planet
import edu.ucne.dragonballplanets.util.Resource

interface PlanetRepository {
    suspend fun getPlanets(
        page: Int,
        limit: Int,
        name: String? = null
    ): Resource<List<Planet>>
    suspend fun getPlanetDetail(id: Int): Resource<Planet>
}