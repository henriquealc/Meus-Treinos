package com.henrique.meustreinos.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.henrique.meustreinos.model.RegistroTreino
import kotlinx.coroutines.flow.Flow

@Dao
interface RegistroDao {
    @Query("SELECT * FROM registros ORDER BY id DESC")
    fun listar(): Flow<List<RegistroTreino>>

    @Insert
    suspend fun inserir(registro: RegistroTreino)

}