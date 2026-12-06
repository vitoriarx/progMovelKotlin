package com.example.conectarapiraca.data.repository

import com.example.conectarapiraca.data.api.RemoteEstabelecimentoApiDataSource
import com.example.conectarapiraca.data.db.EstabelecimentoDao
import com.example.conectarapiraca.domain.Estabelecimento

// Repository com dois Data Sources: local (Room) e remoto (Fake API)
class EstabelecimentoRepository(
    private val localEstabelecimentoDataSource: EstabelecimentoDao,
    private val remoteEstabelecimentoDataSource: RemoteEstabelecimentoApiDataSource,
) {

    suspend fun findByCategoria(categoria: String): List<Estabelecimento> {
        try {
            // 1. Busca os dados atualizados na API
            val estabelecimentos = remoteEstabelecimentoDataSource.findAll()
            // 2. Salva/atualiza no banco local
            localEstabelecimentoDataSource.upsertAll(estabelecimentos)
        } catch (e: Exception) {
            // Sem internet ou erro na API: segue com o que já está salvo no Room
        }

        // 3. O banco local é a fonte única de verdade (funciona offline)
        return localEstabelecimentoDataSource.findByCategoria(categoria)
    }
}
