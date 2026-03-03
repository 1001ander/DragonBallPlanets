package edu.ucne.dragonballplanets.data.remote.api

import edu.ucne.dragonballplanets.data.remote.dto.PlanetDto
import edu.ucne.dragonballplanets.data.remote.dto.PlanetResponseDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface DragonBallApi {

    @GET("planets")
    suspend fun getPlanets(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10
    ): Response<PlanetResponseDto>

    @GET("planets")
    suspend fun searchPlanets(
        @Query("name") name: String
    ): Response<List<PlanetDto>>

    @GET("planets/{id}")
    suspend fun getPlanetDetail(
        @Path("id") id: Int
    ): Response<PlanetDto>
}