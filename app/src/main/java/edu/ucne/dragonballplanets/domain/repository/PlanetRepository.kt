package edu.ucne.dragonballplanets.domain.repository

import edu.ucne.dragonballplanets.domain.model.Planet
import edu.ucne.dragonballplanets.util.Resource
import kotlinx.coroutines.flow.Flow

interface PlanetRepository {
    fun getPlanets(page: Int, limit: Int, name: String?): Flow<Resource<List<Planet>>>
    fun getPlanetDetail(id: Int): Flow<Resource<Planet>>
}