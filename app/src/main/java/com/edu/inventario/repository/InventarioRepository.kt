package com.edu.inventario.repository

import com.edu.inventario.data.ItemDao
import com.edu.inventario.model.ItemInventario
import kotlinx.coroutines.flow.Flow

class InventarioRepository(private val itemDao: ItemDao) {

    val todosOsItens: Flow<List<ItemInventario>> = itemDao.buscarTodos()

    suspend fun adicionarItem(item: ItemInventario) {
        itemDao.inserir(item)
    }

    suspend fun atualizarItem(item: ItemInventario) {
        itemDao.atualizar(item)
    }
}
