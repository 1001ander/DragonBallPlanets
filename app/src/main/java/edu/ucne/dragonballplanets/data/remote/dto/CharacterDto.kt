package edu.ucne.dragonballplanets.data.remote.dto

import edu.ucne.dragonballplanets.domain.model.Character

data class CharacterDto(
    val id: Int,
    val name: String,
    val image: String
) {
    fun toDomain() = Character(
        id = id,
        name = name,
        image = image
    )
}