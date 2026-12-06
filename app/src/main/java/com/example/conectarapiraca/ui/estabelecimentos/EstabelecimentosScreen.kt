package com.example.conectarapiraca.ui.estabelecimentos

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.conectarapiraca.ui.components.CardEstabelecimento
import com.example.conectarapiraca.ui.theme.GreenDark
import com.example.conectarapiraca.ui.theme.TextSecondary

@Composable
fun EstabelecimentosScreen(
    navController: NavController,
    viewModel: EstabelecimentosViewModel
) {
    // A tela apenas observa o estado exposto pelo ViewModel
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {

        TextButton(onClick = { navController.popBackStack() }) {
            Text("← Voltar", color = GreenDark)
        }

        Text(
            uiState.categoria,
            style = MaterialTheme.typography.headlineLarge,
            color = GreenDark,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Text(
            "Encontre os melhores lugares em Arapiraca",
            color = TextSecondary,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }

            uiState.isError -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(uiState.errorMsg, textAlign = TextAlign.Center)
                    Button(
                        onClick = { viewModel.fetchData() },
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text("Tentar novamente")
                    }
                }
            }

            else -> {
                LazyColumn {
                    items(uiState.estabelecimentos) { estabelecimento ->
                        CardEstabelecimento(estabelecimento)
                    }
                }
            }
        }
    }
}
