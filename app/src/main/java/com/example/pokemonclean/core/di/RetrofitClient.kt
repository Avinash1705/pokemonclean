package com.example.pokemonclean.core.di

import android.os.Build
import android.os.Debug
import androidx.core.os.BuildCompat
import com.example.pokemonclean.core.Constants
import com.example.pokemonclean.data.network.PokemonApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private val logging  = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }


    private  val client  =
        OkHttpClient.Builder().addInterceptor(CustomInterceptor()).build()



    private val  retrofit by lazy {
         Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
             .client(client)
            .build()
    }


    fun getApi()  = retrofit.create(PokemonApi::class.java)
}