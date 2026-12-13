package com.example.pruebatarea.recycler

data class Zapato (
    val id: Int,
    val titulo: String,
    val descripcion: String,
    var fav: Boolean = false
)