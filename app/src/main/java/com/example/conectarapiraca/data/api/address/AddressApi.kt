package com.example.conectarapiraca.data.api.address

import com.example.conectarapiraca.domain.Address
import retrofit2.http.GET
import retrofit2.http.Path

interface AddressApi {
    // v2: endereço + geolocalização
    @GET("cep/v2/{cep}")
    suspend fun findByCep(@Path("cep") cep: String): Address

    // v1: mesmo endereço, sem geolocalização. Usada como alternativa
    // quando a v2 falha (os serviços da BrasilAPI às vezes ficam instáveis)
    @GET("cep/v1/{cep}")
    suspend fun findByCepV1(@Path("cep") cep: String): Address
}