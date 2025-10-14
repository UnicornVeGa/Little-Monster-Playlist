package com.example.littlemonsterplaylist.data.remote

import com.example.littlemonsterplaylist.utils.Constants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitHelper {
    fun getRetrofit(): Retrofit {

        // Agregando un interceptor
        val interceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        // Generamos un cliente con el interceptor
        var client = OkHttpClient.Builder().apply {
            addInterceptor(interceptor)
        }.build()

        // Construimos el cliente para consumir el servicio de prueba
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_APIARY)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    }
}