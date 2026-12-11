package com.example.pokemonclean.data.mapper

import com.example.pokemonclean.data.network.dto.PokemonItem
import com.example.pokemonclean.domain.dto.Pokemon

fun PokemonItem.toDomain() : Pokemon{
    return Pokemon(
        id = url.substringBeforeLast("/")
            .substringAfterLast("/")
            .toInt(),
        name = name.replaceFirstChar {
            it.uppercase()
        },
        url = url
    )

}