package com.example.pruebatarea.recycler

data class Zapato (
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val imagen: Int,
    var fav: Boolean = false
)