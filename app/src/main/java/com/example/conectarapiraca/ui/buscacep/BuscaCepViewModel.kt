package com.example.conectarapiraca.ui.buscacep

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.conectarapiraca.data.api.address.AddressApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class BuscaCepViewModel(
    private val addressApi: AddressApi
) : ViewModel() {

    private val _uiState: MutableStateFlow<BuscaCepUiState> =
        MutableStateFlow(BuscaCepUiState())

    val uiState get() = _uiState.asStateFlow()

    // Chamado a cada letra digitada: guarda só números, no máximo 8
    fun onCepChange(novoCep: String) {
        _uiState.update { currentState ->
            currentState.copy(cep = novoCep.filter { it.isDigit() }.take(8))
        }
    }

    // Consulta o CEP na BrasilAPI (Retrofit + Coroutines)
    fun buscarCep() {
        val cep = _uiState.value.cep

        if (cep.length != 8) {
            _uiState.update { currentState ->
                currentState.copy(
                    isError = true,
                    errorMsg = "Digite um CEP válido com 8 números.",
                    address = null
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = true,
                    isError = false,
                    errorMsg = "",
                    address = null
                )
            }

            try {
                val address = try {
                    addressApi.findByCep(cep)
                } catch (e: HttpException) {
                    // A v2 às vezes falha mesmo com CEP válido; tenta a v1
                    Log.w("CONSULTA_CEP", "cep/v2 falhou (${e.code()}), tentando cep/v1")
                    addressApi.findByCepV1(cep)
                }

                if (address.cep.isNullOrBlank() ||
                    address.city.isNullOrBlank() ||
                    address.state.isNullOrBlank()
                ) {
                    throw IllegalStateException("Resposta inválida da API")
                }

                _uiState.update { currentState ->
                    currentState.copy(isLoading = false, address = address)
                }

            } catch (e: HttpException) {
                Log.e("CONSULTA_CEP", "Erro HTTP", e)
                mostrarErro(
                    if (e.code() == 404) "CEP não encontrado. Verifique o número informado."
                    else "Erro na consulta. Código: ${e.code()}"
                )

            } catch (e: IOException) {
                Log.e("CONSULTA_CEP", "Erro de conexão", e)
                mostrarErro("Erro de conexão. Verifique sua internet.")

            } catch (e: Exception) {
                Log.e("CONSULTA_CEP", "Erro inesperado", e)
                mostrarErro("Não foi possível consultar o CEP: ${e.message}")
            }
        }
    }

    private fun mostrarErro(mensagem: String) {
        _uiState.update { currentState ->
            currentState.copy(isLoading = false, isError = true, errorMsg = mensagem)
        }
    }
}
