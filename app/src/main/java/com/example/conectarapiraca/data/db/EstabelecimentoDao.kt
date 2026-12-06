package com.example.conectarapiraca.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.Upsert
import com.example.conectarapiraca.domain.Estabelecimento

// Data Source LOCAL: banco Room
@Dao
interface EstabelecimentoDao {
    @Insert(onConflict = REPLACE)
    suspend fun insertAll(estabelecimentos: List<Estabelecimento>)

    @Upsert
    suspend fun upsertAll(estabelecimentos: List<Estabelecimento>)

    @Query("SELECT * FROM estabelecimentos")
    suspend fun findAll(): List<Estabelecimento>

    @Query("SELECT * FROM estabelecimentos WHERE categoria = :categoria")
    suspend fun findByCategoria(categoria: String): List<Estabelecimento>
}
