package com.example.pokemonclean.domain

import com.example.pokemonclean.data.repository.PokemonRepository
import com.example.pokemonclean.domain.dto.Pokemon

class PokemonUseCase (val repo: PokemonRepository) {


    suspend fun getPokemonListUseCase(limit :Int, offset: Int) :List<Pokemon>{
       return repo.getAllPokemon(limit,offset)
    }
}