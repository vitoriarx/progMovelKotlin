package com.example.conectarapiraca.domain

import androidx.room.Entity
import androidx.room.PrimaryKey

// Mesma classe usada pelo Room (tabela) e pela API (JSON do db.json),
// igual à Accommodation do exemplo do professor.
@Entity(tableName = "estabelecimentos")
data class Estabelecimento(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nome: String = "",
    val categoria: String = "",
    val endereco: String = "",
    val cep: String = "",
    val telefone: String = "",
    val avaliacao: Double = 0.0,
    val imageUrl: String = ""
)
