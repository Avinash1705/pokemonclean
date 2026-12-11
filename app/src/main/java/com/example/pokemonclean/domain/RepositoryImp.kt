package com.example.pokemonclean.domain

import com.example.pokemonclean.data.network.dto.PokemonList
import com.example.pokemonclean.domain.dto.Pokemon

interface RepositoryImp {


    suspend fun getAllPokemon(a:Int, b:Int) : List<Pokemon>
}