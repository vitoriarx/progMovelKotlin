package com.example.conectarapiraca.data.api

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object RetrofitApiHelper {
    private val retrofit: Retrofit = Retrofit.Builder()
        // URL base da Fake API gerada no fake-db-pi.vercel.app a partir do db.json
        // do repositório vitoriarx/api-conectArapiraca (precisa terminar com "/")
        .baseUrl("https://fake-db-pi.vercel.app/dbfake/@M_6pCXv8Eoi6/vitoriarx/api-conectArapiraca/")
        .addConverterFactory(MoshiConverterFactory.create())
        .build()

    val estabelecimentoApi: RemoteEstabelecimentoApiDataSource =
        retrofit.create(RemoteEstabelecimentoApiDataSource::class.java)
}