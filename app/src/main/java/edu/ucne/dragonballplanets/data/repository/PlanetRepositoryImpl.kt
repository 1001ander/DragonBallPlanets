package edu.ucne.dragonballplanets.data.repository

import edu.ucne.dragonballplanets.data.remote.api.DragonBallApi
import edu.ucne.dragonballplanets.domain.model.Planet
import edu.ucne.dragonballplanets.domain.repository.PlanetRepository
import edu.ucne.dragonballplanets.util.Resource
import javax.inject.Inject

class PlanetRepositoryImpl @Inject constructor(
    private val api: DragonBallApi
) : PlanetRepository {

    override suspend fun getPlanets(
        page: Int,
        limit: Int,
        name: String?
    ): Resource<List<Planet>> {
        return try {
            val data = if (name.isNullOrBlank()) {

                val response = api.getPlanets(page, limit)
                response.items?.map { it.toDomain() } ?: emptyList()
            } else {

                val planets = api.searchPlanets(name)
                planets.map { it.toDomain() }
            }
            Resource.Success(data)
        } catch (e: Exception) {
            Resource.Error("Error: ${e.message ?: "Conexión fallida"}")
        }
    }

    override suspend fun getPlanetDetail(id: Int): Resource<Planet> {
        return try {
            val planet = api.getPlanetDetail(id)
            Resource.Success(planet.toDomain())
        } catch (e: Exception) {
            Resource.Error("Error: ${e.message ?: "Planeta no encontrado"}")
        }
    }
}