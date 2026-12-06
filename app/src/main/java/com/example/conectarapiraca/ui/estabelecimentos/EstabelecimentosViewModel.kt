package com.example.conectarapiraca.ui.estabelecimentos

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.conectarapiraca.data.repository.EstabelecimentoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EstabelecimentosViewModel(
    private val estabelecimentoRepository: EstabelecimentoRepository,
    private val categoria: String
) : ViewModel() {

    private val _uiState: MutableStateFlow<EstabelecimentosUiState> =
        MutableStateFlow(EstabelecimentosUiState(categoria = categoria))

    val uiState get() = _uiState.asStateFlow()

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = true,
                    isError = false,
                    errorMsg = ""
                )
            }

            try {
                val estabelecimentos = estabelecimentoRepository.findByCategoria(categoria)
                _uiState.update { currentState ->
                    currentState.copy(
                        estabelecimentos = estabelecimentos,
                        isLoading = false,
                        isError = estabelecimentos.isEmpty(),
                        errorMsg = if (estabelecimentos.isEmpty())
                            "Nenhum estabelecimento encontrado para esta categoria."
                        else ""
                    )
                }
            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = false,
                        isError = true,
                        errorMsg = "Aconteceu um erro ao carregar os estabelecimentos."
                    )
                }
            }
        }
    }
}
