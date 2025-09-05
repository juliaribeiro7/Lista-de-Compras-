package com.example.listadecompras

data class ItemCompra(
    val id: Long = System.currentTimeMillis(),
    val nome: String,
    var comprado: Boolean = false
)