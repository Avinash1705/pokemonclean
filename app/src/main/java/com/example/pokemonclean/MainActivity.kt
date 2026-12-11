package com.example.pokemonclean

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.pokemonclean.core.UiState
import com.example.pokemonclean.core.di.RetrofitClient
import com.example.pokemonclean.data.repository.PokemonRepository
import com.example.pokemonclean.domain.PokemonUseCase
import com.example.pokemonclean.domain.RepositoryImp
import com.example.pokemonclean.domain.dto.Pokemon
import com.example.pokemonclean.presentation.PokemonRecyclerView
import com.example.pokemonclean.presentation.viewmodel.PokemonViewModel
import com.example.pokemonclean.presentation.viewmodel.PokemonViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var viewModel: PokemonViewModel
    lateinit var useCase: PokemonUseCase
    lateinit var adapter: PokemonRecyclerView
    lateinit var recyclerView: RecyclerView
    lateinit var textField : TextView
    lateinit var prevBtn : Button
    lateinit var nextBtn : Button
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
        prevBtn = findViewById(R.id.prev)
        nextBtn = findViewById(R.id.next)
        recyclerView = findViewById(R.id.recyclerView)
        useCase = PokemonUseCase(PokemonRepository(RetrofitClient.getApi()))
        viewModel = ViewModelProvider.create(this, PokemonViewModelFactory(useCase))[PokemonViewModel::class.java]
        viewModel.invoke()
        adapter  = PokemonRecyclerView(this,emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL,false)
        recyclerView.adapter = adapter
        lifecycleScope.launch {
            viewModel.state.collect { state ->
                when(state) {
                    is UiState.Loading  -> {
                        textField.text = "Loading"
                    }
                    is UiState.Success<*> -> {
                        textField.text = state.data.toString()
//                        PokemonRecyclerView(this as Context, state.data as List<Pokemon>)
                        adapter.updateList(state.data as List<Pokemon>)
                    }
                    is UiState.Error  -> {
                        textField.text = state.msg
                    }
                }
            }
        }
        /*Adapter */

        nextBtn.setOnClickListener {
            viewModel.offset += 5
            viewModel.invoke()
        }
        prevBtn.setOnClickListener {
            viewModel.offset -= 5
            viewModel.invoke()
        }
    }
}