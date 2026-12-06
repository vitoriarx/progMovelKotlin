package com.example.conectarapiraca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.conectarapiraca.data.api.RetrofitApiHelper
import com.example.conectarapiraca.data.api.address.RetrofitHelper
import com.example.conectarapiraca.data.db.DatabaseHelper
import com.example.conectarapiraca.data.repository.EstabelecimentoRepository
import com.example.conectarapiraca.ui.buscacep.BuscaCepScreen
import com.example.conectarapiraca.ui.buscacep.BuscaCepViewModel
import com.example.conectarapiraca.ui.estabelecimentos.EstabelecimentosScreen
import com.example.conectarapiraca.ui.estabelecimentos.EstabelecimentosViewModel
import com.example.conectarapiraca.ui.screen.InicioScreen
import com.example.conectarapiraca.ui.theme.ConectArapiracaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Repository com os dois Data Sources: local (Room) e remoto (Fake API)
        val estabelecimentoRepository = EstabelecimentoRepository(
            localEstabelecimentoDataSource = DatabaseHelper.getInstance(applicationContext)
                .estabelecimentoDao(),
            remoteEstabelecimentoDataSource = RetrofitApiHelper.estabelecimentoApi
        )

        setContent {
            val navController = rememberNavController()

            ConectArapiracaApp {
                NavHost(
                    navController = navController,
                    startDestination = "inicioScreen"
                ) {
                    composable("inicioScreen") {
                        InicioScreen(navController = navController)
                    }

                    composable("buscaCepScreen") {
                        // Criando BuscaCepViewModel (API de CEP: BrasilAPI)
                        val buscaCepViewModel: BuscaCepViewModel = viewModel(
                            initializer = {
                                BuscaCepViewModel(addressApi = RetrofitHelper().addressApi)
                            }
                        )

                        BuscaCepScreen(
                            navController = navController,
                            viewModel = buscaCepViewModel
                        )
                    }

                    composable(
                        route = "estabelecimentosScreen/{categoria}",
                        arguments = listOf(navArgument("categoria") { type = NavType.StringType })
                    ) { backStackEntry: NavBackStackEntry ->
                        val categoria = backStackEntry.arguments?.getString("categoria") ?: ""

                        // Criando EstabelecimentosViewModel
                        val estabelecimentosViewModel: EstabelecimentosViewModel = viewModel(
                            initializer = {
                                EstabelecimentosViewModel(
                                    estabelecimentoRepository = estabelecimentoRepository,
                                    categoria = categoria
                                )
                            }
                        )

                        EstabelecimentosScreen(
                            navController = navController,
                            viewModel = estabelecimentosViewModel
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ConectArapiracaApp(
    content: @Composable () -> Unit
) {
    ConectArapiracaTheme {
        // Sem Scaffold: o safeDrawingPadding() afasta o conteúdo da barra de status
        // e da barra de navegação (necessário por causa do enableEdgeToEdge)
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            content()
        }
    }
}
