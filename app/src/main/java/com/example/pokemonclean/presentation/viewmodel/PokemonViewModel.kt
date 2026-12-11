package com.example.pokemonclean.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemonclean.core.UiState
import com.example.pokemonclean.domain.PokemonUseCase
import com.example.pokemonclean.domain.dto.Pokemon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(val useCase: PokemonUseCase) : ViewModel() {
    var limit  = 5
    var offset   = 0
    var _state = MutableStateFlow<UiState<List<Pokemon>>>(UiState.Loading)
    var state = _state.asStateFlow()

    fun invoke() {
        _state.value = UiState.Loading
       viewModelScope.launch {
           try {
               _state.value =  UiState.Success(useCase.getPokemonListUseCase(limit,offset))
           }
           catch (ex: Exception){
               _state.value = UiState.Error(ex.message ?: "Something went wrong")
           }
       }
    }
}