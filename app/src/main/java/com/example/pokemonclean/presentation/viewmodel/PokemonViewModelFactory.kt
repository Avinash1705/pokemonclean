package com.example.pokemonclean.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pokemonclean.domain.PokemonUseCase

class PokemonViewModelFactory(val useCase: PokemonUseCase) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PokemonViewModel(useCase) as T
    }
}