package com.example.conectarapiraca.ui.buscacep

import com.example.conectarapiraca.domain.Address

// Estado da tela de busca de CEP (mesmo padrão do EstabelecimentosUiState)
data class BuscaCepUiState(
    val cep: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMsg: String = "",
    val address: Address? = null
)