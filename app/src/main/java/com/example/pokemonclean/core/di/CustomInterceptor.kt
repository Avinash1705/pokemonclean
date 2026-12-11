package com.example.pokemonclean.core.di

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response

class CustomInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
       val request = chain.request()
        Log.d("customInterceptor", "interceptReq: ${request.body}")
        val response = chain.proceed(request)
        Log.d("customInterceptor", "interceptRes: ${response.body}")
        return  response
    }
}