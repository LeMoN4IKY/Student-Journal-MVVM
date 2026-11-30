package com.example.retrofitapplication.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper {
    private const val Base_Url = "https://jsonplaceholder.typicode.com/" // обязательно слэш на конце

    val api: ApiService by lazy {
        Retrofit.Builder().baseUrl(Base_Url)
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(ApiService::class.java)
    }
}