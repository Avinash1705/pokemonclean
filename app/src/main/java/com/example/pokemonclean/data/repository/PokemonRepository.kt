package com.example.pokemonclean.data.repository

import android.util.Log
import com.example.pokemonclean.data.mapper.toDomain
import com.example.pokemonclean.data.network.PokemonApi
import com.example.pokemonclean.data.network.dto.PokemonList
import com.example.pokemonclean.domain.RepositoryImp
import com.example.pokemonclean.domain.dto.Pokemon

class PokemonRepository(val api : PokemonApi) : RepositoryImp {
    override suspend fun getAllPokemon(
        a: Int,
        b: Int
    ): List<Pokemon> {
        val response = api.getPokemonList(a,b)
       return response.results.map{it.toDomain()}
    }
}