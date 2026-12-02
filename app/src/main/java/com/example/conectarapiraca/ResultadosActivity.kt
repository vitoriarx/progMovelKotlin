package com.example.conectarapiraca //define o pacote que a classe resultadosActivity pertence
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.conectarapiraca.R
import com.example.conectarapiraca.data.remote.RetrofitClient
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class ResultadosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        supportActionBar?.hide()

        setContentView(R.layout.activity_resultados)


        val btnVoltar = findViewById<TextView>(R.id.btnVoltarResultados)
        val edtCep = findViewById<EditText>(R.id.edtBusca)
        val btnConsultar = findViewById<Button>(R.id.btnConsultarCep)
        val txtResultado = findViewById<TextView>(R.id.txtResultadoCep)
        val layoutCategorias = findViewById<LinearLayout>(R.id.layoutCategorias)

        btnVoltar.setOnClickListener {
            finish()
        }


        val btnRestaurantes = findViewById<Button>(
            R.id.btnCategoriaRestaurantes
        )

        val btnAcademias = findViewById<Button>(
            R.id.btnCategoriaAcademias
        )

        val btnLojas = findViewById<Button>(
            R.id.btnCategoriaLojas
        )

        val btnBares = findViewById<Button>(
            R.id.btnCategoriaBares
        )


        layoutCategorias.visibility = View.GONE
        txtResultado.visibility = View.GONE


        btnConsultar.setOnClickListener {

            val cep = edtCep.text.toString().trim()

            if (cep.length != 8 || !cep.all { it.isDigit() }) {

                Toast.makeText(
                    this,
                    "Digite um CEP válido com 8 números",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            //coroutine
            lifecycleScope.launch {

                btnConsultar.isEnabled = false

                txtResultado.visibility = View.VISIBLE
                txtResultado.text = "Consultando endereço..."

                layoutCategorias.visibility = View.GONE

                try {

                    // aqui acontece a comunicação com a BrasilAPI
                    val resposta = RetrofitClient.api.buscarCep(cep)


                    if (resposta.cep.isNullOrBlank() ||
                        resposta.city.isNullOrBlank() ||
                        resposta.state.isNullOrBlank()
                    ) {
                        throw IllegalStateException("Resposta inválida da API")
                    }

                    // Exibicao dos dados retornados pela brasilAPI
                    txtResultado.text = """
                        Endereço encontrado!

                        CEP: ${resposta.cep} 
                        Estado: ${resposta.state}
                        Cidade: ${resposta.city}
                        Bairro: ${resposta.neighborhood?.ifBlank { "Não informado" } ?: "Não informado"} 
                        Rua: ${resposta.street?.ifBlank { "Não informado" } ?: "Não informado"}
                    """.trimIndent()


                    // Exibe categorias após consulta bem-sucedida
                    layoutCategorias.visibility = View.VISIBLE

                    btnRestaurantes.setOnClickListener {
                        abrirSecao("Restaurantes", cep)
                    }

                    btnAcademias.setOnClickListener {
                        abrirSecao("Academias", cep)
                    }

                    btnLojas.setOnClickListener {
                        abrirSecao("Lojas", cep)
                    }

                    btnBares.setOnClickListener {
                        abrirSecao("Bares", cep)
                    }


                } catch (e: HttpException) {

                    txtResultado.text =
                        if (e.code() == 404) {
                            "CEP não encontrado. Verifique o número informado."
                        } else {
                            "Erro na consulta. Código: ${e.code()}"
                        }

                    Log.e("CONSULTA_CEP", "Erro HTTP", e) // Registra o logcat pra poder depurar

                } catch (e: IOException) {

                    txtResultado.text =
                        "Erro de conexão. Verifique sua internet."

                    Log.e("CONSULTA_CEP", "Erro de conexão", e)

                } catch (e: Exception) {

                    txtResultado.text =
                        "Não foi possível consultar o CEP: ${e.message}"

                    Log.e("CONSULTA_CEP", "Erro inesperado", e)

                } finally {///bloco finally é executado ao final do processamento do try e dos possíveis tratamentos de exeção

                    btnConsultar.isEnabled = true
                }
            }
        }
    }


    private fun abrirSecao(nomeSecao: String, cep: String) {

        val intent = Intent(this, SecaoActivity::class.java)

        intent.putExtra("secao", nomeSecao)
        intent.putExtra("cep", cep)

        startActivity(intent)
    }
}