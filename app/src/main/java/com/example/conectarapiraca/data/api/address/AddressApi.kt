package com.example.conectarapiraca.data.api.address

import com.example.conectarapiraca.domain.Address
import retrofit2.http.GET
import retrofit2.http.Path

interface AddressApi {
    @GET("cep/v2/{cep}")
    suspend fun findByCep(@Path("cep") cep: String): Address
}
