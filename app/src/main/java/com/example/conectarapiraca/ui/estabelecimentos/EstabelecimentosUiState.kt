package com.example.conectarapiraca.ui.estabelecimentos

import com.example.conectarapiraca.domain.Estabelecimento

// Estado da tela de estabelecimentos (igual ao ExploreUiState do professor)
data class EstabelecimentosUiState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMsg: String = "",
    val categoria: String = "",
    val estabelecimentos: List<Estabelecimento> = emptyList()
)
