package com.example.conectarapiraca.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.conectarapiraca.domain.Estabelecimento

@Database(
    version = 1, entities = [Estabelecimento::class], exportSchema = false
)
abstract class DatabaseHelper : RoomDatabase() {

    // List DAOs
    abstract fun estabelecimentoDao(): EstabelecimentoDao

    // Database Connection
    companion object {
        fun getInstance(context: Context): DatabaseHelper {
            return Room.databaseBuilder(
                context,
                DatabaseHelper::class.java,
                "conectar_arapiraca.db" // nome novo: não conflita com o banco antigo
            ).build()
        }
    }
}
