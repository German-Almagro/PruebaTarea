package com.example.pruebatarea.viewmodels

import androidx.lifecycle.ViewModel
import com.example.pruebatarea.recycler.Zapato
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListViewModel : ViewModel() {

    private val zapatos = listOf(
        Zapato(1, "Zapatilla Runner Pro", "Ligera y con buena amortiguación, ideal para correr.", fav = true),
        Zapato(2, "Bota de montaña Alpina", "Impermeable y con suela de agarre para senderismo.", fav = true),
        Zapato(3, "Zapato de vestir Oxford", "Piel clásica, perfecto para ocasiones formales."),
        Zapato(4, "Sandalia Playa Sol", "Fresca y cómoda para los días de verano."),
        Zapato(5, "Zapatilla Urban Street", "Estilo casual para el día a día en la ciudad."),
        Zapato(6, "Bota Chelsea Clásica", "Elegante, con elástico lateral y suela resistente.")
    )

    private val _filteredZapatos = MutableStateFlow<List<Zapato>>(zapatos)
    val filteredZapatos: StateFlow<List<Zapato>> = _filteredZapatos.asStateFlow()

    fun filterZapatos(searchText: String) {
        if (searchText.isBlank())
            _filteredZapatos.value = zapatos
        else
            _filteredZapatos.value =
                zapatos.filter { it.titulo.contains(searchText, ignoreCase = true) }
    }
}