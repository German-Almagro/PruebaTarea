package com.example.pruebatarea.viewmodels


import androidx.lifecycle.ViewModel
import com.example.pruebatarea.recycler.Zapato
import com.example.pruebatarea.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ListViewModel : ViewModel() {

    private val zapatos = listOf(
        Zapato(1, "Air force", "Ligera y con buena amortiguación, ideal para correr.",R.drawable.air_force, fav = true),
        Zapato(2, "Adidas superstars", "Zapatilla de puntera de concha y tres rayas, un clásico casual",R.drawable.adidas_superstars, fav = true),
        Zapato(3, "Converse Chuck Taylor All Star", "Lona y suela de goma, la zapatilla de caña alta de siempre",R.drawable.converse ),
        Zapato(4, "Vans Old Skool", "Zapatilla skate con la banda lateral característica de la marca", R.drawable.vans),
        Zapato(5, "New Balance 574", "Comoda y versatil, mezcla de ante y malla para el dia a dia.",R.drawable.new_balance),
        Zapato(6, "Puma Suede Classic", "Ante suave y estilo retro, un básico desde los años 60",R.drawable.puma),
    )

    private val _filteredZapatos = MutableStateFlow<List<Zapato>>(zapatos)
    val filteredZapatos: StateFlow<List<Zapato>> = _filteredZapatos.asStateFlow()

    private var searchText = ""
    private var ascending: Boolean? = null   // null = orden original

    fun filterZapatos(text: String) {
        searchText = text
        updateList()
    }

    fun sortZapatos() {
        ascending = ascending != true         // null -> true -> false -> true ...
        updateList()
    }

    private fun updateList() {
        val filtered =
            if (searchText.isBlank()) zapatos
            else zapatos.filter { it.titulo.contains(searchText, ignoreCase = true) }

        _filteredZapatos.value = when (ascending) {
            true -> filtered.sortedBy { it.titulo.lowercase() }
            false -> filtered.sortedByDescending { it.titulo.lowercase() }
            null -> filtered
        }
    }
}