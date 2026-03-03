package edu.ucne.dragonballplanets.data.remote.remotedatasource

import edu.ucne.dragonballplanets.data.remote.api.DragonBallApi
import edu.ucne.dragonballplanets.data.remote.dto.PlanetDto
import edu.ucne.dragonballplanets.data.remote.dto.PlanetResponseDto
import retrofit2.HttpException
import javax.inject.Inject

class PlanetRemoteDataSource @Inject constructor(
    private val api: DragonBallApi
) {
    suspend fun getPlanets(
        page: Int,
        limit: Int,
        name: String?
    ): Result<List<PlanetDto>> {
        return try {
            if (name.isNullOrBlank()) {
                val response = api.getPlanets(page, limit)
                if (!response.isSuccessful) {
                    Result.failure(Exception("Error de red ${response.code()}"))
                } else {
                    Result.success(response.body()?.items ?: emptyList())
                }
            } else {
                val response = api.searchPlanets(name)
                if (!response.isSuccessful) {
                    Result.failure(Exception("Error de red ${response.code()}"))
                } else {
                    Result.success(response.body() ?: emptyList())
                }
            }
        } catch (e: HttpException) {
            Result.failure(Exception("Error de servidor", e))
        } catch (e: Exception) {
            Result.failure(Exception("Error desconocido", e))
        }
    }

    suspend fun getPlanetDetail(id: Int): Result<PlanetDto> {
        return try {
            val response = api.getPlanetDetail(id)
            if (!response.isSuccessful) {
                Result.failure(Exception("Error de red ${response.code()}"))
            } else {
                Result.success(response.body()!!)
            }
        } catch (e: HttpException) {
            Result.failure(Exception("Error de servidor", e))
        } catch (e: Exception) {
            Result.failure(Exception("Error desconocido", e))
        }
    }
}