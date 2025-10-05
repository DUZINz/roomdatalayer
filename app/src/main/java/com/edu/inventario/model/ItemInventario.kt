package com.edu.inventario.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "inventario")
data class ItemInventario(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nome: String,
    val quantidade: Int,
    val raridade: String
)
