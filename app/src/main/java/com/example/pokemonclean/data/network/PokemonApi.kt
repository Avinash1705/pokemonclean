package com.example.pokemonclean.data.network

import com.example.pokemonclean.data.network.dto.PokemonList
import retrofit2.http.GET
import retrofit2.http.Query


interface PokemonApi {
    @GET("pokemon")
    suspend fun getPokemonList(@Query("limit") limit: Int, @Query("offset") offset: Int): PokemonList
}