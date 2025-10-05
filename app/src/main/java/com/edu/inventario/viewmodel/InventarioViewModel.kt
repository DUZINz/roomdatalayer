package com.edu.inventario.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.edu.inventario.model.ItemInventario
import com.edu.inventario.repository.InventarioRepository
import kotlinx.coroutines.launch

class InventarioViewModel(private val repository: InventarioRepository) : ViewModel() {

    val todosOsItens = repository.todosOsItens

    fun adicionarItem(nome: String, quantidade: Int, raridade: String) {
        viewModelScope.launch {
            repository.adicionarItem(ItemInventario(nome = nome, quantidade = quantidade, raridade = raridade))
        }
    }

    fun atualizarItem(item: ItemInventario) {
        viewModelScope.launch {
            repository.atualizarItem(item)
        }
    }
}

class InventarioViewModelFactory(private val repository: InventarioRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InventarioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return InventarioViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
