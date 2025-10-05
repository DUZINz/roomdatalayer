package com.edu.inventario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.edu.inventario.model.ItemInventario
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {

    @Insert
    suspend fun inserir(item: ItemInventario)

    @Update
    suspend fun atualizar(item: ItemInventario)

    @Query("SELECT * FROM inventario")
    fun buscarTodos(): Flow<List<ItemInventario>>
}
