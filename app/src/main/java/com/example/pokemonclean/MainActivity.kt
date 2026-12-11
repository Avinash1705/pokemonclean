package com.example.pokemonclean

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.pokemonclean.core.UiState
import com.example.pokemonclean.core.di.RetrofitClient
import com.example.pokemonclean.data.repository.PokemonRepository
import com.example.pokemonclean.domain.PokemonUseCase
import com.example.pokemonclean.domain.RepositoryImp
import com.example.pokemonclean.presentation.viewmodel.PokemonViewModel
import com.example.pokemonclean.presentation.viewmodel.PokemonViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var viewModel: PokemonViewModel
    lateinit var useCase: PokemonUseCase
    lateinit var textField : TextView
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        textField = findViewById(R.id.textView)
        useCase = PokemonUseCase(PokemonRepository(RetrofitClient.getApi()))
        viewModel = ViewModelProvider.create(this, PokemonViewModelFactory(useCase))[PokemonViewModel::class.java]
        viewModel.invoke()
        lifecycleScope.launch {
            viewModel.state.collect { state ->
                when(state) {
                    is UiState.Loading  -> {
                        textField.text = "Loading"
                    }
                    is UiState.Success<*> -> {
                        textField.text = state.data.toString()
                    }
                    is UiState.Error  -> {
                        textField.text = state.msg
                    }
                }
            }
        }
    }
}