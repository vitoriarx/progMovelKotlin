package com.example.conectarapiraca.data.api.address

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

class RetrofitHelper {

    private val client = Retrofit.Builder()
        .baseUrl("https://brasilapi.com.br/api/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    val addressApi: AddressApi = client.create(AddressApi::class.java)
}
