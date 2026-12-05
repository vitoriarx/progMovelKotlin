package com.example.conectarapiraca

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.conectarapiraca.data.remote.RetrofitClient
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class ResultadosActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ResultadosScreen(
                onVoltar = {
                    finish()
                },
                onCategoriaClick = { nomeSecao, cep ->

                    val intent = Intent(
                        this,
                        SecaoActivity::class.java
                    )

                    intent.putExtra("secao", nomeSecao)
                    intent.putExtra("cep", cep)

                    startActivity(intent)
                }
            )
        }
    }
}

@Composable
fun ResultadosScreen(
    onVoltar: () -> Unit,
    onCategoriaClick: (String, String) -> Unit
) {

    var cep by remember {
        mutableStateOf("")
    }

    var resultado by remember {
        mutableStateOf("")
    }

    var carregando by remember {
        mutableStateOf(false)
    }

    var mostrarCategorias by remember {
        mutableStateOf(false)
    }

    val scope = rememberCoroutineScope()

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(R.color.background))
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {

            // Botão voltar
            Text(
                text = "← Voltar",
                color = colorResource(R.color.green_dark),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(8.dp)
            )

            androidx.compose.foundation.clickable
            // Título
            Text(
                text = "Encontre estabelecimentos",
                color = colorResource(R.color.green_dark),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 24.dp)
            )

            // Descrição
            Text(
                text = "Informe seu CEP para consultar seu endereço e explorar as categorias disponíveis.",
                color = colorResource(R.color.text_secondary),
                fontSize = 15.sp,
                modifier = Modifier.padding(top = 10.dp, bottom = 24.dp)
            )

            // Campo de CEP
            OutlinedTextField(
                value = cep,
                onValueChange = { novoCep ->
                    cep = novoCep.filter { it.isDigit() }.take(8)
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Digite seu CEP (somente números)")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                singleLine = true,
                enabled = !carregando
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botão consultar
            Button(
                onClick = {

                    if (cep.length != 8) {

                        resultado = "Digite um CEP válido com 8 números."
                        mostrarCategorias = false

                    } else {

                        scope.launch {

                            carregando = true
                            mostrarCategorias = false
                            resultado = "Consultando endereço..."

                            try {

                                val resposta =
                                    RetrofitClient.api.buscarCep(cep)

                                if (
                                    resposta.cep.isNullOrBlank() ||
                                    resposta.city.isNullOrBlank() ||
                                    resposta.state.isNullOrBlank()
                                ) {
                                    throw IllegalStateException(
                                        "Resposta inválida da API"
                                    )
                                }

                                resultado = """
                                    Endereço encontrado!

                                    CEP: ${resposta.cep}
                                    Estado: ${resposta.state}
                                    Cidade: ${resposta.city}
                                    Bairro: ${resposta.neighborhood?.ifBlank { "Não informado" } ?: "Não informado"}
                                    Rua: ${resposta.street?.ifBlank { "Não informado" } ?: "Não informado"}
                                """.trimIndent()

                                mostrarCategorias = true

                            } catch (e: HttpException) {

                                resultado =
                                    if (e.code() == 404) {
                                        "CEP não encontrado. Verifique o número informado."
                                    } else {
                                        "Erro na consulta. Código: ${e.code()}"
                                    }

                                Log.e("CONSULTA_CEP", "Erro HTTP", e)

                            } catch (e: IOException) {

                                resultado =
                                    "Erro de conexão. Verifique sua internet."

                                Log.e("CONSULTA_CEP", "Erro de conexão", e)

                            } catch (e: Exception) {

                                resultado =
                                    "Não foi possível consultar o CEP: ${e.message}"

                                Log.e("CONSULTA_CEP", "Erro inesperado", e)

                            } finally {

                                carregando = false
                            }
                        }
                    }
                },
                enabled = !carregando,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.green_primary),
                    contentColor = colorResource(R.color.white)
                )
            ) {

                Text(
                    text = if (carregando) {
                        "Consultando..."
                    } else {
                        "Consultar CEP"
                    },
                    fontWeight = FontWeight.Bold
                )
            }

            // Resultado da consulta
            if (resultado.isNotEmpty()) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 24.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = colorResource(R.color.white)
                    )
                ) {

                    Text(
                        text = resultado,
                        color = colorResource(R.color.text_primary),
                        fontSize = 15.sp,
                        lineHeight = 23.sp,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }

            // Categorias
            if (mostrarCategorias) {

                Text(
                    text = "Explore por categoria",
                    color = colorResource(R.color.green_dark),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 28.dp, bottom = 8.dp)
                )

                Text(
                    text = "Escolha o tipo de estabelecimento que deseja encontrar.",
                    color = colorResource(R.color.text_secondary),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                val categorias = listOf(
                    "Restaurantes",
                    "Academias",
                    "Lojas",
                    "Bares"
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    categorias.forEach { categoria ->

                        Button(
                            onClick = {
                                onCategoriaClick(categoria, cep)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(R.color.gold_light),
                                contentColor = colorResource(R.color.green_dark)
                            )
                        ) {

                            Text(
                                text = categoria,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
