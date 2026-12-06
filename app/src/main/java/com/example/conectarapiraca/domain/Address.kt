package com.example.conectarapiraca.domain

// Resposta da BrasilAPI (cep/v2). Bairro e rua podem vir nulos
// para CEPs gerais (ex.: 57300000), por isso são String?.
data class Address(
    val cep: String?,
    val state: String?,
    val city: String?,
    val neighborhood: String?,
    val street: String?,
)
