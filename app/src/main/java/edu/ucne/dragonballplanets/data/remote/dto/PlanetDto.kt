package edu.ucne.dragonballplanets.data.remote.dto

import edu.ucne.dragonballplanets.domain.model.Planet

data class PlanetDto(
    val id: Int,
    val name: String,
    val isDestroyed: Boolean,
    val description: String,
    val image: String,
    val characters: List<CharacterDto> = emptyList()
) {
    fun toDomain() = Planet(
        id = id,
        name = name,
        isDestroyed = isDestroyed,
        description = description,
        image = image,
        characters = characters.map { it.toDomain() }
    )
}