package com.example.conectarapiraca.ui.buscacep

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.conectarapiraca.R

// Tela de busca de CEP. A lógica fica no BuscaCepViewModel;
// a tela apenas observa o uiState e repassa as ações do usuário.
@Composable
fun BuscaCepScreen(
    navController: NavController,
    viewModel: BuscaCepViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    // Texto do card de resultado, montado a partir do estado
    val address = uiState.address
    val resultado = when {
        uiState.isLoading -> "Consultando endereço..."
        uiState.isError -> uiState.errorMsg
        address != null -> """
            Endereço encontrado!

            CEP: ${address.cep}
            Estado: ${address.state}
            Cidade: ${address.city}
            Bairro: ${address.neighborhood?.ifBlank { "Não informado" } ?: "Não informado"}
            Rua: ${address.street?.ifBlank { "Não informado" } ?: "Não informado"}
        """.trimIndent()
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.background))
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {

        // Botão voltar
        Text(
            text = "← Voltar",
            color = colorResource(R.color.green_dark),
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .clickable { navController.popBackStack() }
                .padding(8.dp)
        )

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
            value = uiState.cep,
            onValueChange = { viewModel.onCepChange(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Digite seu CEP (somente números)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            enabled = !uiState.isLoading
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botão consultar
        Button(
            onClick = { viewModel.buscarCep() },
            enabled = !uiState.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.green_primary),
                contentColor = colorResource(R.color.white)
            )
        ) {
            Text(
                text = if (uiState.isLoading) "Consultando..." else "Consultar CEP",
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

        // Categorias (só aparecem depois de um CEP válido)
        if (address != null && !uiState.isLoading) {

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

            val categorias = listOf("Restaurantes", "Academias", "Lojas", "Bares")

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                categorias.forEach { categoria ->
                    Button(
                        onClick = {
                            // Navega para a tela de estabelecimentos (NavHost)
                            navController.navigate("estabelecimentosScreen/$categoria")
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorResource(R.color.gold_light),
                            contentColor = colorResource(R.color.green_dark)
                        )
                    ) {
                        Text(text = categoria, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}