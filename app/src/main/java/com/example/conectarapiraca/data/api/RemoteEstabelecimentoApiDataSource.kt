package com.example.conectarapiraca.data.api

import com.example.conectarapiraca.domain.Estabelecimento
import retrofit2.http.GET
import retrofit2.http.Path

// Data Source REMOTO: Fake API (fake-db-pi.vercel.app) gerada a partir do db.json
interface RemoteEstabelecimentoApiDataSource {
    @GET("estabelecimentos")
    suspend fun findAll(): List<Estabelecimento>

    @GET("estabelecimentos/{id}")
    suspend fun findById(@Path("id") id: Int): Estabelecimento
}
